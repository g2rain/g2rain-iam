package com.g2rain.iam.client;

import com.g2rain.basis.api.UserInternalApi;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * Basis 用户无隔离查询 Feign 客户端。
 */
@HttpExchange("/internal/user")
public interface UserInternalClient extends UserInternalApi {
}
