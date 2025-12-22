package com.security.demo.Authentication.Dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class signUpResponse {
    private Long id;
    private String email;
}
