package com.fate.match.profile;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface ProfilePhotoMapper {
    List<String> findByProfileId(@Param("profileId") Long profileId);

    void deleteByProfileId(@Param("profileId") Long profileId);

    void insertBatch(@Param("profileId") Long profileId, @Param("photoUrls") List<String> photoUrls);
}
