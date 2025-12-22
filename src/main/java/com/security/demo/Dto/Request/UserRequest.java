package com.security.demo.Dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {
    @Email

    private String email;
    @NotEmpty(message = "Password cannot be empty")
    @Length(min = 6, message = "Password must be at least 6 characters long")
    private String password;
}
