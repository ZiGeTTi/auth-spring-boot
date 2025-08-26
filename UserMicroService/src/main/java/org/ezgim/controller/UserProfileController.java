package org.ezgim.controller;


import lombok.RequiredArgsConstructor;
import org.ezgim.document.UserProfile;
import org.ezgim.dto.request.CreateUserRequestDto;
import org.ezgim.dto.response.UserProfileListResponse;
import org.ezgim.service.UserProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import static org.ezgim.config.RestApis.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(USERPROFILE)
public class UserProfileController {
    private final UserProfileService userProfileService;

    @PostMapping(CREATE_USERPROFILE)
    public ResponseEntity<Boolean> createUserProfile(@RequestBody CreateUserRequestDto dto){
        userProfileService.createUserProfile(dto);
        return ResponseEntity.ok(true);
    }

    @GetMapping(GETALL_USERPROFILES)
    public ResponseEntity<List<UserProfileListResponse>> getAll(){
        return ResponseEntity.ok(userProfileService.getAll());
    }
}
