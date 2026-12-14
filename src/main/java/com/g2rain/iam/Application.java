package com.g2rain.iam;


import com.g2rain.iam.client.ApplicationAuthorizationClient;
import com.g2rain.iam.client.ApplicationClient;
import com.g2rain.iam.client.IdpEmployeeClient;
import com.g2rain.iam.client.IdpEnterpriseApplicationAuthorizationClient;
import com.g2rain.iam.client.IdpEnterpriseOrganClient;
import com.g2rain.iam.client.IdpPassportClient;
import com.g2rain.iam.client.LoginClient;
import com.g2rain.iam.client.LoginTokenClient;
import com.g2rain.iam.client.MemberClient;
import com.g2rain.iam.client.OrganClient;
import com.g2rain.iam.client.PassportClient;
import com.g2rain.iam.client.PassportIdpBindingClient;
import com.g2rain.iam.client.PassportIdpBindingInternalClient;
import com.g2rain.iam.client.UserClient;
import com.g2rain.iam.client.UserInternalClient;
import com.g2rain.iam.client.WechatWorkMemberClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.service.registry.ImportHttpServices;

/**
 * <p>{@code Application} 是 Spring Boot 启动类，用于启动整个应用程序。</p>
 *
 * <p><b>主要功能：</b></p>
 * <ul>
 *     <li>自动启动 Spring Boot 应用上下文</li>
 *     <li>加载并初始化所有配置和组件</li>
 * </ul>
 *
 * <p><b>注解说明：</b></p>
 * <ul>
 *     <li>{@link SpringBootApplication}：组合注解，包含：
 *         <ul>
 *             <li>{@link org.springframework.boot.autoconfigure.SpringBootApplication}：开启自动配置</li>
 *             <li>{@link org.springframework.context.annotation.ComponentScan}：开启组件扫描</li>
 *             <li>{@link org.springframework.context.annotation.Configuration}：声明配置类</li>
 *         </ul>
 *     </li>
 * </ul>
 *
 * <p><b>使用示例：</b></p>
 * <pre>{@code
 * // 启动应用
 * Application.main(new String[]{});
 * }</pre>
 *
 * @author alpha
 * @since 2025/10/6
 */
@ImportHttpServices(group = "g2rain-basis", types = {
    OrganClient.class,
    ApplicationAuthorizationClient.class,
    UserInternalClient.class,
    UserClient.class,
    PassportIdpBindingInternalClient.class,
    PassportIdpBindingClient.class,
    IdpPassportClient.class,
    PassportClient.class,
    ApplicationClient.class,
    LoginTokenClient.class,
    LoginClient.class,
    IdpEnterpriseOrganClient.class,
    IdpEmployeeClient.class,
    IdpEnterpriseApplicationAuthorizationClient.class
})
@ImportHttpServices(group = "g2rain-member", types = {
    MemberClient.class, WechatWorkMemberClient.class
})
@EnableDiscoveryClient
@SpringBootApplication
public class Application {

    /**
     * 应用入口方法，启动 Spring Boot 应用。
     *
     * @param args 启动参数
     */
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
