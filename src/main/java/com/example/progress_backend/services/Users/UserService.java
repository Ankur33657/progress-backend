package com.example.progress_backend.services.Users;

import com.example.progress_backend.dtos.User.UserResponseDto;
import com.example.progress_backend.modules.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {
    Page<UserResponseDto> getAllUsers(Pageable pageable);
}
