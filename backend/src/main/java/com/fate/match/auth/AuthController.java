package com.fate.match.auth;

import com.fate.match.config.WechatProperties;
import com.fate.match.user.UserMapper;
import me.chanjar.weixin.common.api.WxConsts;
import me.chanjar.weixin.common.bean.WxOAuth2UserInfo;
import me.chanjar.weixin.common.bean.oauth2.WxOAuth2AccessToken;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.view.RedirectView;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserMapper users;
    private final WxMpService wxMpService;
    private final WechatProperties wechatProperties;

    public AuthController(UserMapper users, WxMpService wxMpService, WechatProperties wechatProperties) {
        this.users = users;
        this.wxMpService = wxMpService;
        this.wechatProperties = wechatProperties;
    }

    @GetMapping("/wechat/start")
    public RedirectView wechatStart() {
        return new RedirectView(buildWechatBaseAuthorizeUrl());
    }

    @GetMapping("/wechat/entry")
    public RedirectView wechatEntry() {
        return new RedirectView(buildWechatBaseAuthorizeUrl());
    }

    @GetMapping("/wechat/userinfo/start")
    public RedirectView wechatUserinfoStart() {
        return new RedirectView(buildWechatUserinfoAuthorizeUrl());
    }

    @GetMapping("/wechat/oauth-config")
    public WechatOAuthConfig wechatOAuthConfig() {
        return new WechatOAuthConfig(wechatProperties.getAppId());
    }

    @GetMapping("/wechat/debug-url")
    public WechatAuthDebug wechatDebugUrl() {
        String publicBaseUrl = normalizeBaseUrl(wechatProperties.getPublicBaseUrl(), "app.wechat.public-base-url");
        String callbackUrl = buildUserinfoCallbackUrl();
        return new WechatAuthDebug(
                wechatProperties.getAppId(),
                publicBaseUrl,
                normalizeBaseUrl(wechatProperties.getFrontendBaseUrl(), "app.wechat.frontend-base-url"),
                callbackUrl,
                callbackDomain(callbackUrl),
                WxConsts.OAuth2Scope.SNSAPI_USERINFO,
                "wechat_login",
                buildWechatUserinfoAuthorizeUrl()
        );
    }

    @GetMapping("/wechat/callback")
    public WechatLoginResponse wechatBaseCallback(@RequestParam String code) throws WxErrorException {
        WxOAuth2AccessToken accessToken = wxMpService.getOAuth2Service().getAccessToken(code);
        return loginByOpenid(defaultText(accessToken.getOpenId(), "wechat-" + UUID.randomUUID()));
    }

    @GetMapping("/wechat/userinfo/callback")
    public WechatLoginResponse wechatCallback(@RequestParam String code) throws WxErrorException {
        WxOAuth2AccessToken accessToken = wxMpService.getOAuth2Service().getAccessToken(code);
        WxOAuth2UserInfo userInfo = wxMpService.getOAuth2Service().getUserInfo(accessToken, "zh_CN");

        String openid = defaultText(userInfo.getOpenid(), accessToken.getOpenId());
        String nickname = defaultText(userInfo.getNickname(), "微信用户");
        String avatar = defaultText(userInfo.getHeadImgUrl(), defaultAvatar(openid));
        String token = UUID.randomUUID().toString();
        users.upsertWechatUserinfo(openid, nickname, avatar, token);

        return new WechatLoginResponse(token, nickname, avatar);
    }

    private WechatLoginResponse loginByOpenid(String openid) {
        String token = UUID.randomUUID().toString();
        users.upsertWechatBase(openid, "微信用户", defaultAvatar(openid), token);
        return new WechatLoginResponse(token, null, null);
    }

    private String buildWechatBaseAuthorizeUrl() {
        return wxMpService.getOAuth2Service().buildAuthorizationUrl(
                buildBaseCallbackUrl(),
                WxConsts.OAuth2Scope.SNSAPI_BASE,
                "wechat_base"
        );
    }

    private String buildWechatUserinfoAuthorizeUrl() {
        return wxMpService.getOAuth2Service().buildAuthorizationUrl(
                buildUserinfoCallbackUrl(),
                WxConsts.OAuth2Scope.SNSAPI_USERINFO,
                "wechat_login"
        );
    }

    private String buildBaseCallbackUrl() {
        return normalizeBaseUrl(wechatProperties.getPublicBaseUrl(), "app.wechat.public-base-url")
                + "/api/auth/wechat/callback";
    }

    private String buildUserinfoCallbackUrl() {
        return normalizeBaseUrl(wechatProperties.getPublicBaseUrl(), "app.wechat.public-base-url")
                + "/api/auth/wechat/userinfo/callback";
    }

    private String defaultAvatar(String openid) {
        return "https://api.dicebear.com/8.x/thumbs/svg?seed=" + openid;
    }

    private String normalizeBaseUrl(String value, String name) {
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(name + " 未配置");
        }
        return value.endsWith("/") ? value.substring(0, value.length() - 1) : value;
    }

    private String callbackDomain(String callbackUrl) {
        return URI.create(callbackUrl).getHost();
    }

    private String defaultText(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }

    public record WechatAuthDebug(
            String appId,
            String publicBaseUrl,
            String frontendBaseUrl,
            String callbackUrl,
            String requiredWebAuthDomain,
            String scope,
            String state,
            String authorizeUrl
    ) {
    }

    public record WechatOAuthConfig(String appId) {
    }

    public record WechatLoginResponse(String token, String nickname, String avatarUrl) {
    }
}
