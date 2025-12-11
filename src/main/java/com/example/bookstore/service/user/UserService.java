package com.example.bookstore.service.user;

import com.example.bookstore.dto.request.UserRequest;
import com.example.bookstore.dto.response.UserResponse;

public interface UserService {
    UserResponse save(UserRequest userRequest);
}
