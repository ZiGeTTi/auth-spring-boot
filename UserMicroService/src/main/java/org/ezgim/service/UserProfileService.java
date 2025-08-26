package org.ezgim.service;

import lombok.RequiredArgsConstructor;
import org.ezgim.document.UserProfile;
import org.ezgim.dto.request.CreateUserRequestDto;
import org.ezgim.dto.response.UserProfileListResponse;
import org.ezgim.repository.UserProfileRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserProfileService {
    private final UserProfileRepository userProfileRepository;

    public void createUserProfile(CreateUserRequestDto dto) {
        userProfileRepository.save(UserProfile.builder().
                authId(dto.getAuthId()).
                username(dto.getUsername()).
                email(dto.getEmail()).
                build());
    }
    @Cacheable("get-all-userprofiles")
    public List<UserProfileListResponse> getAll() {
        var list = userProfileRepository.findAll();
      return toUserProfileResponse(list);
    }

    private static List<UserProfileListResponse> toUserProfileResponse(List<UserProfile> list) {
        return list.stream().map(userProfile -> UserProfileListResponse.builder()
                        .id(userProfile.getId())
                        .authId(userProfile.getAuthId())
                        .username(userProfile.getUsername())
                        .email(userProfile.getEmail())
                        .build())
                .toList();
    }
}
