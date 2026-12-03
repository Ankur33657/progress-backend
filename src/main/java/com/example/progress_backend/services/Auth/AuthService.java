package com.example.progress_backend.services.Auth;

import com.example.progress_backend.dtos.User.LoginResponseDto;
import com.example.progress_backend.dtos.User.UserLoginDto;
import com.example.progress_backend.dtos.User.UserRequestDto;
import com.example.progress_backend.dtos.User.UserResponseDto;

public interface AuthService {
    UserResponseDto CreateUser(UserRequestDto userRequestDto);
    LoginResponseDto loginUser(UserLoginDto userLoginDto);
}
