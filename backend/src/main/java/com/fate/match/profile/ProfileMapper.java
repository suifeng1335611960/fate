package com.fate.match.profile;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface ProfileMapper {
    Optional<Profile> findMine(@Param("userId") Long userId);

    List<Profile> findOpposite(@Param("currentUserId") Long currentUserId, @Param("targetGender") String targetGender);

    Optional<Profile> findById(@Param("profileId") Long profileId, @Param("currentUserId") Long currentUserId);

    void updateUserGender(@Param("userId") Long userId, @Param("gender") String gender);

    void save(@Param("userId") Long userId, @Param("profile") ProfileRequest profile);

    void addFavorite(@Param("userId") Long userId, @Param("profileId") Long profileId);

    void removeFavorite(@Param("userId") Long userId, @Param("profileId") Long profileId);

    List<FavoriteSummary> myFavorites(@Param("userId") Long userId);

    List<FavoriteSummary> favoritedMe(@Param("userId") Long userId);
}
