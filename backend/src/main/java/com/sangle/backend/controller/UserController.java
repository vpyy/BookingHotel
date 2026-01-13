package com.sangle.backend.controller;


import com.sangle.backend.DTO.Reponse.ApiResponse;
import com.sangle.backend.DTO.Reponse.BookingResponse;
import com.sangle.backend.DTO.Reponse.UserDTO;
import com.sangle.backend.DTO.Request.UserCreateDTO;
import com.sangle.backend.DTO.Request.UserUpdateDTO;
import com.sangle.backend.Service.UserService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@FieldDefaults(level = AccessLevel.PRIVATE)

public class UserController {
    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    ApiResponse<UserDTO>createUser(@RequestBody @Valid UserCreateDTO request)
    {
        return ApiResponse.success("create new user success", userService.createUser(request));

    }

    @PutMapping("/{id}")
    ApiResponse<UserDTO> updateUser(@PathVariable long id,@RequestBody UserUpdateDTO request)
    {
        return ApiResponse.success("update user success", userService.updateUser(id,request));
    }

    @GetMapping
    ApiResponse<List<UserDTO>> getUsers()
    {
        var authentication= SecurityContextHolder.getContext().getAuthentication();
        log.info("gmail : {}", authentication.getName());
        authentication.getAuthorities().forEach(grantedAuthority -> log.info(grantedAuthority.getAuthority()));

        return ApiResponse.success("get all user success", userService.getusers());
    }

    @GetMapping("/{id}")

    ApiResponse<UserDTO> getUser(@PathVariable long id)
    {
        return ApiResponse.success("get user by id successfully", userService.getuser(id));
    }
    @GetMapping("/get-user-booking-history/{id}")
    ApiResponse<List<BookingResponse>> getUserBookingHistory(@PathVariable long id)
    {
        return ApiResponse.success("get user booking history by id successfully", userService.getUserBookingHistory(id));
    }
    @GetMapping("/myInfo")
    ApiResponse<UserDTO> getMyInfo()
    {
        return ApiResponse.success("get my info successfully", userService.myInfo());
    }

    @DeleteMapping("/{id}")
    ApiResponse<String> deleteUser(@PathVariable long id)
    {
        userService.deleteUser(id);
        return ApiResponse.success("user has been delete");
    }



}