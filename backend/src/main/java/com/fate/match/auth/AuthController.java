package com.fate.match.auth;

import com.fate.match.config.WechatProperties;
import com.fate.match.user.User;
import com.fate.match.user.UserMapper;
import me.chanjar.weixin.common.api.WxConsts;
import me.chanjar.weixin.common.bean.WxOAuth2UserInfo;
import me.chanjar.weixin.common.bean.oauth2.WxOAuth2AccessToken;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.mp.api.WxMpService;
import org.springframework.web.util.UriComponentsBuilder;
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

    @PostMapping("/mock-login")
    public LoginResponse mockLogin(@RequestBody MockLoginRequest request) {
        String openid = request.openid() == null || request.openid().isBlank()
                ? "mock-" + UUID.randomUUID()
                : request.openid();
        String nickname = defaultText(request.nickname(), "MALE".equals(request.gender()) ? "随风" : "祈愿熊");
        String avatar = defaultText(request.avatarUrl(), "https://api.dicebear.com/8.x/thumbs/svg?seed=" + nickname);
        String token = UUID.randomUUID().toString();
        users.upsertMock(openid, nickname, avatar, request.gender(), token);
        User user = users.findByToken(token).orElseThrow();
        return LoginResponse.from(user);
    }

    @GetMapping("/wechat/start")
    public RedirectView wechatStart() {
        return new RedirectView(buildWechatAuthorizeUrl());
    }

    @GetMapping("/wechat/debug-url")
    public WechatAuthDebug wechatDebugUrl() {
        String publicBaseUrl = normalizeBaseUrl(wechatProperties.getPublicBaseUrl(), "app.wechat.public-base-url");
        String callbackUrl = buildCallbackUrl();
        return new WechatAuthDebug(
                wechatProperties.getAppId(),
                publicBaseUrl,
                normalizeBaseUrl(wechatProperties.getFrontendBaseUrl(), "app.wechat.frontend-base-url"),
                callbackUrl,
                callbackDomain(callbackUrl),
                WxConsts.OAuth2Scope.SNSAPI_USERINFO,
                "wechat_login",
                buildWechatAuthorizeUrl()
        );
    }

    @GetMapping("/wechat/callback")
    public RedirectView wechatCallback(@RequestParam String code) throws WxErrorException {
        WxOAuth2AccessToken accessToken = wxMpService.getOAuth2Service().getAccessToken(code);
        WxOAuth2UserInfo userInfo = wxMpService.getOAuth2Service().getUserInfo(accessToken, "zh_CN");

        String openid = defaultText(userInfo.getOpenid(), accessToken.getOpenId());
        String unionid = blankToNull(userInfo.getUnionId());
        String nickname = defaultText(userInfo.getNickname(), "微信用户");
        String avatar = defaultText(userInfo.getHeadImgUrl(), "https://api.dicebear.com/8.x/thumbs/svg?seed=" + openid);
        String token = UUID.randomUUID().toString();
        users.upsertWechat(openid, unionid, nickname, avatar, token);

        String frontendUrl = normalizeBaseUrl(wechatProperties.getFrontendBaseUrl(), "app.wechat.frontend-base-url");
        String redirectUrl = UriComponentsBuilder.fromUriString(frontendUrl)
                .queryParam("token", token)
                .build()
                .toUriString();
        return new RedirectView(redirectUrl);
    }

    private String buildWechatAuthorizeUrl() {
        return wxMpService.getOAuth2Service().buildAuthorizationUrl(
                buildCallbackUrl(),
                WxConsts.OAuth2Scope.SNSAPI_USERINFO,
                "wechat_login"
        );
    }

    private String buildCallbackUrl() {
        return normalizeBaseUrl(wechatProperties.getPublicBaseUrl(), "app.wechat.public-base-url")
                + "/api/auth/wechat/callback";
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

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value;
    }

    public record MockLoginRequest(String openid, String nickname, String avatarUrl, String gender) {
        public MockLoginRequest {
            gender = "MALE".equals(gender) ? "MALE" : "FEMALE";
        }
    }

    public record LoginResponse(Long id, String token, String nickname, String avatarUrl, String gender) {
        static LoginResponse from(User user) {
            return new LoginResponse(user.id(), user.token(), user.nickname(), user.avatarUrl(), user.gender());
        }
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
}
