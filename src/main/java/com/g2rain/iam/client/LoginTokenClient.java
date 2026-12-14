package com.g2rain.iam.client;


import com.g2rain.basis.api.LoginTokenApi;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * @author alpha
 * @since 2026/1/16
 */
@HttpExchange("/login_token")
public interface LoginTokenClient extends LoginTokenApi {
}
