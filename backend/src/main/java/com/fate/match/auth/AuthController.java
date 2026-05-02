package com.fate.match.auth;

import com.fate.match.user.User;
import com.fate.match.user.UserMapper;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserMapper users;

    public AuthController(UserMapper users) {
        this.users = users;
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

    private String defaultText(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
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
}
