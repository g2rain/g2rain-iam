package com.g2rain.iam.client;


import com.g2rain.basis.api.LoginApi;
import org.springframework.web.service.annotation.HttpExchange;

/**
 * @author alpha
 * @since 2026/1/16
 */
@HttpExchange("/internal_auth")
public interface LoginClient extends LoginApi {
}
