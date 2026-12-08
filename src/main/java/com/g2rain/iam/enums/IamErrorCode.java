package com.g2rain.iam.enums;


import com.g2rain.common.exception.ErrorCode;
import com.g2rain.common.exception.ErrorKind;

/**
 * IAM 业务错误码枚举
 *
 * @author Alpha
 */
public enum IamErrorCode implements ErrorCode {

    /**
     * 刷新 Token 已过期
     */
    REFRESH_TOKEN_EXPIRED("iam.40102", ErrorKind.UNAUTHENTICATED, "刷新 Token 过期"),

    /**
     * 钉钉 OAuth state 无效或已过期
     */
    DINGTALK_OAUTH_INVALID_STATE("iam.40011", ErrorKind.INVALID_ARGUMENT, "无效或已过期的 state"),

    /**
     * 钉钉授权码换票失败
     */
    DINGTALK_TOKEN_EXCHANGE_FAILED("iam.50210", ErrorKind.UPSTREAM_FAILED, "钉钉换票失败"),

    /**
     * 钉钉用户信息获取失败
     */
    DINGTALK_USERINFO_FAILED("iam.50211", ErrorKind.UPSTREAM_FAILED, "钉钉用户信息获取失败"),

    /**
     * Stream 发码时钉钉账号未绑定通行证
     */
    DINGTALK_STREAM_USER_NOT_BOUND("iam.40012", ErrorKind.INVALID_ARGUMENT, "钉钉账号未绑定系统通行证"),

    /**
     * 查询 passport_idp_binding 失败（身份源通用）
     */
    IDP_BINDING_LOOKUP_FAILED("iam.50212", ErrorKind.UPSTREAM_FAILED, "身份源绑定查询失败，请稍后重试"),

    /**
     * IdP 登录会话缺少 passportId（身份源通用）
     */
    IDP_SESSION_PASSPORT_MISSING("iam.50213", ErrorKind.INTERNAL, "身份源登录会话缺少通行证标识"),

    /**
     * 授权码与当前 OAuth 客户端不匹配
     */
    OAUTH_AUTHORIZATION_CODE_CLIENT_MISMATCH("iam.40015", ErrorKind.INVALID_ARGUMENT, "授权码与当前客户端不匹配"),

    /**
     * 授权码绑定的应用与 Client DPoP acd 不匹配
     */
    OAUTH_AUTHORIZATION_CODE_APPLICATION_MISMATCH("iam.40046", ErrorKind.INVALID_ARGUMENT, "授权码与当前应用不匹配"),

    /**
     * 授权确认会话无效或跨会话篡改
     */
    OAUTH_CONSENT_SESSION_INVALID("iam.40047", ErrorKind.INVALID_ARGUMENT, "授权确认会话无效或已过期"),

    /**
     * 授权事务无效、过期或流程 Cookie 不匹配
     */
    AUTH_TRANSACTION_INVALID("iam.40048", ErrorKind.INVALID_ARGUMENT, "授权流程无效或已过期，请从业务侧重新发起"),

    /**
     * 授权事务状态不允许当前操作
     */
    AUTH_TRANSACTION_STATE_INVALID("iam.40049", ErrorKind.INVALID_ARGUMENT, "授权流程状态不正确，请刷新后重试"),

    /**
     * 通行证绑定钉钉 state 无效或已过期
     */
    DINGTALK_PASSPORT_BIND_INVALID_STATE("iam.40016", ErrorKind.INVALID_ARGUMENT, "绑定会话已失效，请重新发起绑定"),

    /**
     * 通行证绑定缺少登录凭证
     */
    DINGTALK_PASSPORT_BIND_UNAUTHORIZED("iam.40103", ErrorKind.UNAUTHENTICATED, "请先登录后再绑定钉钉"),

    /**
     * 通行证绑定会话缺少 passportId 或 organId
     */
    DINGTALK_PASSPORT_BIND_CONTEXT_INVALID("iam.40017", ErrorKind.INVALID_ARGUMENT, "绑定会话上下文无效"),

    /**
     * Access Token 与当前客户端 DPoP 公钥不匹配
     */
    TOKEN_DPOP_KEY_MISMATCH("iam.40018", ErrorKind.INVALID_ARGUMENT, "Token 与客户端 DPoP 密钥不匹配"),

    /**
     * 通行证绑定钉钉失败（未分类或系统异常）
     */
    DINGTALK_PASSPORT_BIND_FAILED("iam.40019", ErrorKind.INVALID_ARGUMENT, "绑定失败，请稍后重试"),

    /**
     * 钉钉通讯录 access token 获取失败
     */
    DINGTALK_CONTACT_ACCESS_TOKEN_FAILED("iam.50220", ErrorKind.UPSTREAM_FAILED, "钉钉通讯录 access token 获取失败"),

    /**
     * 钉钉通讯录拉取失败
     */
    DINGTALK_CONTACT_FETCH_FAILED("iam.50221", ErrorKind.UPSTREAM_FAILED, "钉钉通讯录拉取失败"),

    /**
     * 钉钉通讯录凭证未配置
     */
    DINGTALK_CONTACT_CREDENTIAL_MISSING("iam.50222", ErrorKind.FAILED_PRECONDITION, "钉钉通讯录凭证未配置"),

    /**
     * 钉钉通讯录接入形态暂不支持
     */
    DINGTALK_CONTACT_BIND_MODE_UNSUPPORTED("iam.40022", ErrorKind.INVALID_ARGUMENT, "钉钉通讯录同步暂不支持该接入形态"),

    /**
     * 钉钉成员缺少 unionId
     */
    DINGTALK_CONTACT_UNION_ID_MISSING("iam.50223", ErrorKind.UPSTREAM_FAILED, "钉钉成员缺少 unionId：{0:param}"),

    /**
     * 通讯录同步请求的 IdP 应用标识与 IAM 配置不一致
     */
    DINGTALK_CONTACT_APPLICATION_MISMATCH("iam.40023", ErrorKind.INVALID_ARGUMENT, "钉钉通讯录应用标识与 IAM 配置不一致"),

    /**
     * 通讯录同步请求的企业标识与 IAM 配置不一致
     */
    DINGTALK_CONTACT_CORP_MISMATCH("iam.40024", ErrorKind.INVALID_ARGUMENT, "钉钉通讯录企业标识与 IAM 配置不一致"),

    WECOM_OAUTH_INVALID_STATE("iam.40030", ErrorKind.INVALID_ARGUMENT, "企业微信登录 state 无效或已过期"),

    WECOM_CREDENTIAL_MISSING("iam.40031", ErrorKind.INVALID_ARGUMENT, "企业微信应用凭证未配置"),

    WECOM_TOKEN_EXCHANGE_FAILED("iam.50230", ErrorKind.UPSTREAM_FAILED, "企业微信换票失败"),

    WECOM_USERINFO_FAILED("iam.50231", ErrorKind.UPSTREAM_FAILED, "企业微信用户信息获取失败"),

    WECOM_ENTERPRISE_NOT_AUTHORIZED("iam.40032", ErrorKind.INVALID_ARGUMENT, "当前企业尚未安装或已取消企业微信第三方应用"),

    WECOM_AGENT_MISMATCH("iam.40033", ErrorKind.INVALID_ARGUMENT, "企业微信登录应用与企业安装授权不一致"),

    WECOM_CALLBACK_INVALID("iam.40034", ErrorKind.INVALID_ARGUMENT, "企业微信授权回调验签或解密失败"),

    /**
     * Stream / 消息应用发码时企业微信账号未绑定通行证
     */
    WECOM_STREAM_USER_NOT_BOUND("iam.40035", ErrorKind.INVALID_ARGUMENT, "企业微信账号未绑定系统通行证"),

    WECOM_AUTHORIZATION_EXCHANGE_FAILED("iam.50232", ErrorKind.UPSTREAM_FAILED, "企业微信安装授权换取永久授权码失败"),

    WECOM_CREDENTIAL_ENCRYPTION_FAILED("iam.50233", ErrorKind.INTERNAL, "企业微信永久授权凭证加密失败"),

    WECOM_CALLBACK_TIMESTAMP_INVALID("iam.40036", ErrorKind.INVALID_ARGUMENT, "企业微信回调时间戳超出允许偏差"),

    WECOM_CALLBACK_REPLAY("iam.40037", ErrorKind.INVALID_ARGUMENT, "企业微信回调请求疑似重放"),

    WECOM_CS_BINDING_NOT_FOUND("iam.40038", ErrorKind.FAILED_PRECONDITION, "企业微信客服回调绑定未配置或未启用"),

    WECOM_CS_ORGAN_RESOLVE_FAILED("iam.40039", ErrorKind.INVALID_ARGUMENT, "无法解析企业微信客服回调对应的平台租户"),

    MEMBER_RESOLVE_CODE_INVALID("iam.40040", ErrorKind.INVALID_ARGUMENT, "会员解析授权码无效或已过期"),

    MEMBER_TOKEN_ISSUE_DENIED("iam.40041", ErrorKind.INVALID_ARGUMENT, "当前会员状态不允许签发访问令牌"),

    /**
     * MEMBER Token 不允许通过 exchange_token 换取员工会话
     */
    MEMBER_EXCHANGE_NOT_ALLOWED("iam.40044", ErrorKind.INVALID_ARGUMENT, "会员令牌不允许交换为员工令牌"),

    /**
     * 普通员工扫码时企业尚未映射到平台机构
     */
    IDP_ENTERPRISE_ORGAN_NOT_READY("iam.40042", ErrorKind.INVALID_ARGUMENT, "企业尚未在平台初始化，请联系管理员开通租户"),

    /**
     * 非钉钉/企微管理员尝试开通租户
     */
    TENANT_PROVISION_ADMIN_REQUIRED("iam.40043", ErrorKind.INVALID_ARGUMENT, "仅钉钉或企业微信管理员可初始化租户"),

    /**
     * IdP 管理员断言失败
     */
    IDP_ADMIN_ASSERTION_FAILED("iam.40044", ErrorKind.INVALID_ARGUMENT, "无法确认当前账号为企业管理员"),

    /**
     * 企业微信登录用户类型与请求意图不匹配
     */
    WECOM_USER_TYPE_INVALID("iam.40045", ErrorKind.INVALID_ARGUMENT, "企业微信登录用户类型与请求不匹配"),

    /**
     * 求交后无可用登录方式
     */
    AUTH_POLICY_NO_LOGIN_METHOD("iam.40050", ErrorKind.INVALID_ARGUMENT, "该应用未配置可用登录方式"),

    /**
     * 当前冻结策略不允许该登录方式
     */
    AUTH_POLICY_METHOD_DENIED("iam.40051", ErrorKind.INVALID_ARGUMENT, "当前应用不允许此登录方式"),

    /**
     * 当前冻结策略不允许注册
     */
    AUTH_POLICY_REGISTER_DENIED("iam.40052", ErrorKind.INVALID_ARGUMENT, "当前应用不允许注册"),

    /**
     * 授权码与当前客户端 DPoP 公钥不匹配
     */
    OAUTH_AUTHORIZATION_CODE_KEY_MISMATCH("iam.40053", ErrorKind.INVALID_ARGUMENT, "授权码与当前客户端密钥不匹配"),

    /**
     * 匿名授权缺少接入码或客户端公钥
     */
    ANONYMOUS_AUTH_INVALID("iam.40054", ErrorKind.INVALID_ARGUMENT, "匿名授权须携带接入码与客户端公钥"),

    /**
     * 客户端公钥无效：仅支持 ES256（EC P-256）
     */
    CLIENT_PUBLIC_KEY_INVALID("iam.40055", ErrorKind.INVALID_ARGUMENT, "客户端公钥无效，仅支持 ES256（P-256）"),

    /**
     * 匿名 Token 不允许通过 exchange_token 换取员工会话
     */
    ANONYMOUS_EXCHANGE_NOT_ALLOWED("iam.40056", ErrorKind.INVALID_ARGUMENT, "匿名令牌不允许交换为员工令牌");

    private final String code;

    private final ErrorKind kind;

    private final String messageTemplate;

    /**
     * 构造系统错误码
     *
     * @param code            错误码（遵循4xxx客户端错误，5xxx服务器错误）
     * @param kind            错误语义类别
     * @param messageTemplate 消息模板（支持{0:param}顺序占位符或{key}键值对占位符）
     */
    IamErrorCode(String code, ErrorKind kind, String messageTemplate) {
        this.code = code;
        this.kind = kind;
        this.messageTemplate = messageTemplate;
    }

    @Override
    public String code() {
        return code;
    }

    @Override
    public ErrorKind kind() {
        return kind;
    }

    @Override
    public String messageTemplate() {
        return messageTemplate;
    }
}
