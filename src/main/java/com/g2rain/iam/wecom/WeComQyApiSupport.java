package com.g2rain.iam.wecom;


import com.g2rain.common.exception.BusinessException;
import com.g2rain.common.json.JsonCodec;
import com.g2rain.common.json.JsonCodecFactory;
import com.g2rain.common.utils.Strings;
import com.g2rain.iam.enums.IamErrorCode;
import org.slf4j.Logger;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.JsonNode;

import java.net.URI;
import java.util.Objects;

/**
 * 企业微信 qyapi 公共 HTTP 与 JSON 解析工具
 */
final class WeComQyApiSupport {

    static final String API = "https://qyapi.weixin.qq.com/cgi-bin";
    private static final JsonCodec JSON = JsonCodecFactory.instance();

    private WeComQyApiSupport() {
    }

    static JsonNode getJson(
        Logger log,
        RestClient restClient,
        String url,
        IamErrorCode failure
    ) {
        try {
            String body = restClient.get().uri(URI.create(url)).retrieve()
                .body(String.class);
            return parseAndValidate(log, body, failure);
        } catch (RestClientException exception) {
            log.warn("[wecom] GET request failed", exception);
            throw new BusinessException(failure);
        }
    }

    static JsonNode postJson(
        Logger log,
        RestClient restClient,
        String url,
        JsonNode request,
        IamErrorCode failure
    ) {
        try {
            String body = restClient.post().uri(URI.create(url))
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve().body(String.class);
            return parseAndValidate(log, body, failure);
        } catch (RestClientException exception) {
            log.warn("[wecom] POST request failed", exception);
            throw new BusinessException(failure);
        }
    }

    static JsonNode parseAndValidate(
        Logger log,
        String body,
        IamErrorCode failure
    ) {
        try {
            JsonNode response = JSON.str2node(body == null ? "" : body);
            if (Objects.isNull(response)) {
                throw new BusinessException(failure);
            }
            if (response.path("errcode").asInt(0) != 0) {
                log.warn("[wecom] API errcode={} errmsg={}",
                    response.path("errcode").asInt(), response.path("errmsg").asString());
                throw new BusinessException(failure);
            }
            return response;
        } catch (JacksonException exception) {
            log.error("failed to parseAndValidate", exception);
            throw new BusinessException(failure);
        }
    }

    static String requiredText(JsonNode node, String field, IamErrorCode failure) {
        String value = textAny(node, field);
        if (Strings.isBlank(value)) {
            throw new BusinessException(failure);
        }
        return value;
    }

    static String textAny(JsonNode node, String... fields) {
        if (Objects.isNull(node)) {
            return "";
        }
        for (String field : fields) {
            if (node.hasNonNull(field)) {
                String value = node.get(field).asString();
                if (Strings.isNotBlank(value)) {
                    return value.trim();
                }
            }
        }
        return "";
    }
}
