package com.example.progress_backend.controller;

import com.example.progress_backend.dtos.User.UserRequestDto;
import com.example.progress_backend.dtos.User.UserResponseDto;
import com.example.progress_backend.modules.User;
import com.example.progress_backend.services.Users.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<Page<UserResponseDto>> getAllUsers(@RequestParam(defaultValue = "0") int page,
                                                             @RequestParam(defaultValue = "20") int size,
                                                             @RequestParam(defaultValue = "id") String sortBy ){
        Sort sort= Sort.by(Sort.Direction.fromString("asc"),sortBy);
        Pageable pageable= PageRequest.of(page,size,sort);
        return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers(pageable));
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> getCurrentUser(@RequestHeader("X-User-Id") String id){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getCurrentUser(Long.parseLong(id)));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDto> getUser(@PathVariable Long userId){
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUser(userId));
    }

    @PutMapping("/me")
    public ResponseEntity<UserResponseDto> UpdateUser(@RequestHeader("X-User-Id") String id,@RequestBody UserRequestDto user){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(userService.UpdateUser(Long.parseLong(id),user);
    }




//    develop
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/test")
    public String testRoute( @RequestHeader("X-User-Id") String id,
                             @RequestHeader("X-User-Email") String email,
                             @RequestHeader("X-User-Role") String role) {


        return "User ID: " + id + ", Email: " + email + ", Role: " + role;
    }



}
