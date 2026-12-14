package com.g2rain.iam.client;

import com.g2rain.basis.api.IdpPassportInternalApi;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * Basis IdP Passport 解析 Feign 客户端。
 */
@HttpExchange("/internal/idp_passport")
public interface IdpPassportClient extends IdpPassportInternalApi {
}
