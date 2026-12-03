package com.example.progress_backend.services.Users;

import com.example.progress_backend.dtos.User.UserResponseDto;
import com.example.progress_backend.modules.User;
import com.example.progress_backend.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Page<UserResponseDto> getAllUsers(Pageable pageable) {
        Page<User> users=userRepository.findAll(pageable);
        return users.map(user->UserResponseDto.toUserResponseDto(user));
    }
}
