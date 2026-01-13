package com.sangle.backend.Mapper;

import com.sangle.backend.DTO.Request.UserCreateDTO;
import com.sangle.backend.DTO.Reponse.UserDTO;
import com.sangle.backend.DTO.Request.UserUpdateDTO;
import com.sangle.backend.Entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    //map tu userCreateDTO vao user
    User toUser(UserCreateDTO request);

    //map tu userUpdatDTO vao user
    void updateUser(@MappingTarget User user, UserUpdateDTO request);

    //map tu user vao UserDTO
    UserDTO toUserResponse(User user);

    //map tu userRequest vao entity user sau do map tu entity user vao userReponse

    List<UserDTO> toUserResponseList(List<User> users);

}