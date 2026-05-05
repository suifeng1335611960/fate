package com.fate.match.profile;

import com.fate.match.auth.CurrentUser;
import com.fate.match.common.ApiException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api")
public class ProfileController {
    private final CurrentUser currentUser;
    private final ProfileMapper profiles;
    private final ProfilePhotoMapper photos;

    public ProfileController(CurrentUser currentUser, ProfileMapper profiles, ProfilePhotoMapper photos) {
        this.currentUser = currentUser;
        this.profiles = profiles;
        this.photos = photos;
    }

    @GetMapping("/me")
    public MeResponse me(HttpServletRequest request) {
        var user = currentUser.require(request);
        var profile = profiles.findMine(user.id()).map(this::withPhotos).orElse(null);
        return new MeResponse(user.id(), user.nickname(), user.avatarUrl(), user.gender(), user.wechatProfileReady(), profile);
    }

    @PutMapping("/me/profile")
    @Transactional
    public Map<String, String> saveProfile(HttpServletRequest request, @RequestBody ProfileRequest body) {
        var user = currentUser.require(request);
        validate(body);
        profiles.updateUserGender(user.id(), body.gender());
        profiles.save(user.id(), body);
        var saved = profiles.findMine(user.id()).orElseThrow();
        photos.deleteByProfileId(saved.id());
        List<String> photoUrls = cleanPhotos(body.photoUrls());
        if (!photoUrls.isEmpty()) {
            photos.insertBatch(saved.id(), photoUrls);
        }
        return Map.of("message", "保存成功");
    }

    @GetMapping("/profiles")
    public List<ProfileResponse> list(HttpServletRequest request) {
        var user = currentUser.require(request);
        String targetGender = "FEMALE".equals(user.gender()) ? "MALE" : "FEMALE";
        return profiles.findOpposite(user.id(), targetGender).stream().map(this::withPhotos).toList();
    }

    @GetMapping("/profiles/{id}")
    public ProfileResponse detail(HttpServletRequest request, @PathVariable Long id) {
        var user = currentUser.require(request);
        return withPhotos(profiles.findById(id, user.id())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "资料不存在")));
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

    @GetMapping("/favorites/mine")
    public List<FavoriteSummary> myFavorites(HttpServletRequest request) {
        var user = currentUser.require(request);
        return profiles.myFavorites(user.id());
    }

    @GetMapping("/favorites/favorited-me")
    public List<FavoriteSummary> favoritedMe(HttpServletRequest request) {
        var user = currentUser.require(request);
        return profiles.favoritedMe(user.id());
    }

    private void validate(ProfileRequest body) {
        if (!"MALE".equals(body.gender()) && !"FEMALE".equals(body.gender())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "请选择性别");
        }
        requireText(body.maritalStatus(), "请选择婚姻状况");
        requireText(body.education(), "请选择学历");
        requireText(body.job(), "请填写职业");
        requireText(body.hometown(), "请填写家乡地");
        requireText(body.residence(), "请填写工作地");
        requireText(body.income(), "请填写月收入");
        requireText(body.carStatus(), "请选择车子情况");
        requireText(body.houseStatus(), "请选择房子情况");
        requireText(body.marriagePlan(), "请选择期望结婚时间");
        requireText(body.wechatNo(), "请填写微信号");
        requireText(body.phone(), "请填写手机号");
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

    private void requireText(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, message);
        }
    }

    private ProfileResponse withPhotos(Profile profile) {
        return ProfileResponse.from(profile, photos.findByProfileId(profile.id()));
    }

    private List<String> cleanPhotos(List<String> photoUrls) {
        if (photoUrls == null) {
            return List.of();
        }
        return photoUrls.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(url -> !url.isBlank())
                .limit(9)
                .toList();
    }

    public record MeResponse(Long id, String nickname, String avatarUrl, String gender, Boolean wechatProfileReady, ProfileResponse profile) {
    }
}
