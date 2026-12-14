package com.g2rain.iam.client;

import com.g2rain.basis.api.UserApi;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * Basis user Feign 客户端。
 */
@HttpExchange("/user")
public interface UserClient extends UserApi {
}
