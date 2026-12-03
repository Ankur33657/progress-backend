package com.example.progress_backend.dtos.User;
import com.example.progress_backend.modules.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDto {

    private Long id;
    private String email;
    private String employmentStatus;
    private String userRole;


     public static UserResponseDto toUserResponseDto(User user){
         return new UserResponseDto(user.getId(),user.getEmail(),user.getEmploymentStatus().toString(),
                 user.getUserRole().toString());
     }


}
