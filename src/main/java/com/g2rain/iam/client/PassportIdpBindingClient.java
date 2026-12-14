package com.g2rain.iam.client;

import com.g2rain.basis.api.PassportIdpBindingApi;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * Basis passport_idp_binding Feign 客户端。
 */
@HttpExchange("/passport_idp_binding")
public interface PassportIdpBindingClient extends PassportIdpBindingApi {
}
