package com.g2rain.iam.service;

import com.g2rain.common.enums.SessionType;
import com.g2rain.common.exception.BusinessException;
import com.g2rain.common.exception.SystemErrorCode;
import com.g2rain.common.model.Result;
import com.g2rain.common.web.TokenJWTPayload;
import com.g2rain.iam.client.LoginTokenClient;
import com.g2rain.iam.utils.IamUtils;
import com.g2rain.iam.vo.TokenVo;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.jwk.Curve;
import com.nimbusds.jose.jwk.ECKey;
import com.nimbusds.jose.jwk.gen.ECKeyGenerator;
import com.nimbusds.jwt.SignedJWT;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.text.ParseException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * 验证 IAM 签发令牌时绑定访客 ID。
 *
 * @author alpha
 * @since 2026/11/26
 */
class TokenServiceVisitorIdTest {

    private static final String APPLICATION_CODE = "test-app";

    private TokenService tokenService;
    private LoginTokenClient loginTokenClient;
    private ECKey signingKey;
    private String clientPublicKey;

    @BeforeEach
    void setUp() throws JOSEException {
        signingKey = new ECKeyGenerator(Curve.P_256)
            .keyID("test-key")
            .generate();
        clientPublicKey = signingKey.toPublicJWK().toJSONString();
        TokenKeyManager tokenKeyManager = mock(TokenKeyManager.class);
        when(tokenKeyManager.getActiveKey()).thenReturn(signingKey);
        tokenService = new TokenService(tokenKeyManager);
        loginTokenClient = mock(LoginTokenClient.class);
        ReflectionTestUtils.setField(tokenService, "loginTokenClient", loginTokenClient);
    }

    @Test
    void employeeTokenIncludesVisitorIdReturnedByBasis() throws Exception {
        TokenJWTPayload payload = payload(SessionType.USER, 101L);
        when(loginTokenClient.findVisitorId(101L, IamUtils.thumbprint(clientPublicKey)))
            .thenReturn(Result.success(701L));

        SignedJWT signedJWT = issue(payload);

        assertEquals(701L, signedJWT.getJWTClaimsSet().getLongClaim("visitorId"));
        verify(loginTokenClient).findVisitorId(101L, IamUtils.thumbprint(clientPublicKey));
    }

    @Test
    void employeeTokenOmitsVisitorIdWhenBasisHasNoMatch() throws Exception {
        TokenJWTPayload payload = payload(SessionType.USER, 101L);
        when(loginTokenClient.findVisitorId(101L, IamUtils.thumbprint(clientPublicKey)))
            .thenReturn(Result.success(null));

        SignedJWT signedJWT = issue(payload);

        assertNull(signedJWT.getJWTClaimsSet().getLongClaim("visitorId"));
    }

    @Test
    void anonymousTokenDoesNotLookUpOrIncludeVisitorId() throws Exception {
        TokenJWTPayload payload = payload(SessionType.ANONYMOUS, 101L);

        SignedJWT signedJWT = issue(payload);

        assertNull(signedJWT.getJWTClaimsSet().getLongClaim("visitorId"));
        verify(loginTokenClient, never()).findVisitorId(101L, IamUtils.thumbprint(clientPublicKey));
    }

    @Test
    void newlyIssuedTokenLooksUpVisitorAgainForCurrentOrgan() throws Exception {
        TokenJWTPayload payload = payload(SessionType.USER, 202L);
        when(loginTokenClient.findVisitorId(202L, IamUtils.thumbprint(clientPublicKey)))
            .thenReturn(Result.success(802L));

        SignedJWT signedJWT = issue(payload);

        assertEquals(802L, signedJWT.getJWTClaimsSet().getLongClaim("visitorId"));
        verify(loginTokenClient).findVisitorId(202L, IamUtils.thumbprint(clientPublicKey));
    }

    @Test
    void basisFailureDoesNotPreventTokenIssuance() throws Exception {
        TokenJWTPayload payload = payload(SessionType.USER, 101L);
        when(loginTokenClient.findVisitorId(101L, IamUtils.thumbprint(clientPublicKey)))
            .thenThrow(new BusinessException(SystemErrorCode.REMOTE_SERVICE_ERROR, "basis", "unavailable"));

        SignedJWT signedJWT = issue(payload);

        assertNull(signedJWT.getJWTClaimsSet().getLongClaim("visitorId"));
    }

    private SignedJWT issue(TokenJWTPayload payload) throws ParseException {
        TokenVo token = ReflectionTestUtils.invokeMethod(
            tokenService,
            "doGenerateToken",
            APPLICATION_CODE,
            payload,
            false
        );
        return SignedJWT.parse(token.getToken());
    }

    private TokenJWTPayload payload(SessionType sessionType, Long organId) {
        TokenJWTPayload payload = new TokenJWTPayload();
        payload.setSessionType(sessionType);
        payload.setOrganId(organId);
        payload.setUserId(1001L);
        payload.setClientId("test-client");
        payload.setClientPublicKey(clientPublicKey);
        payload.setVisitorId(999L);
        return payload;
    }
}
