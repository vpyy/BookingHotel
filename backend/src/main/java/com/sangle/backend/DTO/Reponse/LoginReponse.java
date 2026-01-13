package com.sangle.backend.DTO.Reponse;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginReponse {
    boolean authenticated;
    String token;
    String role;

    // Thêm builder method thủ công
    public static LoginReponseBuilder builder() {
        return new LoginReponseBuilder();
    }

    public static class LoginReponseBuilder {
        private boolean authenticated;
        private String token;
        private String role;

        public LoginReponseBuilder authenticated(boolean authenticated) {
            this.authenticated = authenticated;
            return this;
        }

        public LoginReponseBuilder token(String token) {
            this.token = token;
            return this;
        }

        public LoginReponseBuilder role(String role) {
            this.role = role;
            return this;
        }

        public LoginReponse build() {
            LoginReponse response = new LoginReponse();
            response.authenticated = this.authenticated;
            response.token = this.token;
            response.role = this.role;
            return response;
        }
    }
}