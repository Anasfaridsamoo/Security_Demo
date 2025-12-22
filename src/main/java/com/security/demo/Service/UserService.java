package com.security.demo.Service;

import com.security.demo.Dto.Request.UserRequest;
import com.security.demo.Dto.Response.UserResponse;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;
import java.util.List;

public interface UserService {
    UserResponse CreateUser(UserRequest userRequest);

    Page<UserResponse> getAll(int page, int size);

    void DeleteUser(Long userId);
}
