package org.ezgim.controller;

import org.ezgim.dto.request.LoginDto;
import org.ezgim.dto.request.ReqisterRequestDto;
import org.ezgim.entity.Auth;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.ezgim.service.AuthService;

import static org.ezgim.configs.RestApis.LOGIN;
import static org.ezgim.configs.RestApis.REGISTER;

@RestController
@RequestMapping()
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping(REGISTER)
    public ResponseEntity<Auth> register(@RequestBody ReqisterRequestDto dto) {
        return ResponseEntity.ok(authService.Register(dto));
    }
    @PostMapping(LOGIN)
    public ResponseEntity<String> login(@RequestBody LoginDto dto) {
        return ResponseEntity.ok(authService.Login(dto));
    }
}
