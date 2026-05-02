package com.fate.match.profile;

import com.fate.match.auth.CurrentUser;
import com.fate.match.common.ApiException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ProfileController {
    private final CurrentUser currentUser;
    private final ProfileMapper profiles;

    public ProfileController(CurrentUser currentUser, ProfileMapper profiles) {
        this.currentUser = currentUser;
        this.profiles = profiles;
    }

    @GetMapping("/me")
    public MeResponse me(HttpServletRequest request) {
        var user = currentUser.require(request);
        return new MeResponse(user.id(), user.nickname(), user.avatarUrl(), user.gender(), profiles.findMine(user.id()).orElse(null));
    }

    @PutMapping("/me/profile")
    public Map<String, String> saveProfile(HttpServletRequest request, @RequestBody ProfileRequest body) {
        var user = currentUser.require(request);
        validate(body);
        profiles.updateUserGender(user.id(), body.gender());
        profiles.save(user.id(), body);
        return Map.of("message", "保存成功");
    }

    @GetMapping("/profiles")
    public List<Profile> list(HttpServletRequest request) {
        var user = currentUser.require(request);
        if (user.gender() == null || user.gender().isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "请先发布资料并选择性别");
        }
        String targetGender = "MALE".equals(user.gender()) ? "FEMALE" : "MALE";
        return profiles.findOpposite(user.id(), targetGender);
    }

    @GetMapping("/profiles/{id}")
    public Profile detail(HttpServletRequest request, @PathVariable Long id) {
        var user = currentUser.require(request);
        return profiles.findById(id, user.id())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "资料不存在"));
    }

    @PostMapping("/favorites/{profileId}")
    public Map<String, String> favorite(HttpServletRequest request, @PathVariable Long profileId) {
        var user = currentUser.require(request);
        profiles.addFavorite(user.id(), profileId);
        return Map.of("message", "已收藏");
    }

    @DeleteMapping("/favorites/{profileId}")
    public Map<String, String> unfavorite(HttpServletRequest request, @PathVariable Long profileId) {
        var user = currentUser.require(request);
        profiles.removeFavorite(user.id(), profileId);
        return Map.of("message", "已取消收藏");
    }

    private void validate(ProfileRequest body) {
        if (!"MALE".equals(body.gender()) && !"FEMALE".equals(body.gender())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "请选择性别");
        }
        if (body.birthYear() == null || body.birthYear() < 1950 || body.birthYear() > 2008) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "请填写正确出生年份");
        }
        if (body.heightCm() == null || body.heightCm() < 120 || body.heightCm() > 230) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "请填写正确身高");
        }
        if (body.weightKg() == null || body.weightKg() < 30 || body.weightKg() > 180) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "请填写正确体重");
        }
    }

    public record MeResponse(Long id, String nickname, String avatarUrl, String gender, Profile profile) {
    }
}
