package com.sangle.backend.controller;

import com.sangle.backend.DTO.Request.LoginRequest;
import com.sangle.backend.DTO.Reponse.ApiResponse;
import com.sangle.backend.DTO.Reponse.LoginReponse;
import com.sangle.backend.Service.AuthService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RequiredArgsConstructor
public class AuthController {
    @Autowired
    AuthService authService;


    @PostMapping("/log-in")
    ApiResponse<LoginReponse> login(@RequestBody LoginRequest request)
    {
        var result=authService.authenticated(request);
        return ApiResponse.success(result);

    }
}