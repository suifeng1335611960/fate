package com.fate.match.auth;

import com.fate.match.common.ApiException;
import com.fate.match.user.User;
import com.fate.match.user.UserMapper;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class CurrentUser {
    private final UserMapper users;

    public CurrentUser(UserMapper users) {
        this.users = users;
    }

    public User require(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "请先登录");
        }
        return users.findByToken(header.substring(7))
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "登录已失效"));
    }

    public User requireToken(String token) {
        return users.findByToken(token)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "登录已失效"));
    }
}
