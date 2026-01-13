package com.sangle.backend.DTO.Reponse;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.sangle.backend.Entity.User;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDTO {

    long id;
    String email;
    String name;
    String phoneNumber;
    Set<String> roles;


}