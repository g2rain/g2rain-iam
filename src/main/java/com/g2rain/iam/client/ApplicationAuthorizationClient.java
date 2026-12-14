package com.g2rain.iam.client;

import com.g2rain.basis.api.ApplicationAuthorizationApi;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * 应用授权 Feign 客户端，对接 g2rain-basis {@code /application_authorization}。
 * <p>IAM consent 确认开通使用 hidden 接口 {@code activate_self}；预览由 IAM 本地拼装。</p>
 */
@HttpExchange("/application_authorization")
public interface ApplicationAuthorizationClient extends ApplicationAuthorizationApi {
}
