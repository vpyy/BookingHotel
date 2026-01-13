package com.sangle.backend.DTO.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserCreateDTO {

    @NotBlank(message = "email kh dc de trong")
    @Email(message = "email đúng định dạng")
    String email;
    String name;
    @Size(min = 8, message = "mat khau phai co it nhat 8 ki tu")
    String password;
    String phoneNumber;

    // Thêm getter methods thủ công
    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }




}