package com.example.progress_backend.services.Auth;

import com.example.progress_backend.config.JwtHelper;
import com.example.progress_backend.dtos.User.LoginResponseDto;
import com.example.progress_backend.dtos.User.UserLoginDto;
import com.example.progress_backend.dtos.User.UserRequestDto;
import com.example.progress_backend.dtos.User.UserResponseDto;
import com.example.progress_backend.dtos.types.UserRole;
import com.example.progress_backend.exceptions.BadRequestException;
import com.example.progress_backend.exceptions.NotFoundException;
import com.example.progress_backend.exceptions.UnAuthorizedException;
import com.example.progress_backend.modules.User;
import com.example.progress_backend.repository.UserRepository;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;
import java.util.Collections;
import java.util.Optional;

@Service
public class AuthServiceImpl implements  AuthService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private JwtHelper jwtHelper;

    public AuthServiceImpl(UserRepository userRepository,PasswordEncoder passwordEncoder,JwtHelper jwtHelper) {
        this.userRepository = userRepository;
        this.passwordEncoder=passwordEncoder;
        this.jwtHelper=jwtHelper;
    }

    @Override
    public UserResponseDto CreateUser(UserRequestDto userRequestDto) {
        Optional<User> u=userRepository.findByEmail(userRequestDto.getEmail());
        if(u.isPresent())throw new BadRequestException("USER_ALREADY_EXIST");
       User user= new User();
       user.setEmail(userRequestDto.getEmail());
       user.setPassword(passwordEncoder.encode(userRequestDto.getPassword()));
       user.setEmploymentStatus(userRequestDto.getEmploymentStatus());
       user.setUserRole(UserRole.ROLE_USER);
       userRepository.save(user);
        return UserResponseDto.toUserResponseDto(user);
    }

    @Override
    public LoginResponseDto loginUser(UserLoginDto userLoginDto) {
        User user=userRepository.findByEmail(userLoginDto.getEmail()).orElseThrow(
                ()->new UnAuthorizedException("INVALID_CREDENTIALS")
        );
        if(!passwordEncoder.matches(userLoginDto.getPassword(),user.getPassword())){
            throw new UnAuthorizedException("INVALID_CREDENTIALS");
        }
        String token=jwtHelper.generateToken(user.getEmail(),user.getUserRole().name(),user.getId());
        return new LoginResponseDto(token);

    }
}
