package org.ezgim.UserProfileManager;

import org.ezgim.dto.request.CreateUserRequestDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import static org.ezgim.configs.RestApis.CREATE_USERPROFILE;

@FeignClient(url = "http://localhost:9092/dev/v1/user-profile", name = "user-profile-manager")
public interface UserProfileManager {
    @PostMapping(CREATE_USERPROFILE)
    ResponseEntity<Boolean> createUserProfile(@RequestBody CreateUserRequestDto dto);
}
