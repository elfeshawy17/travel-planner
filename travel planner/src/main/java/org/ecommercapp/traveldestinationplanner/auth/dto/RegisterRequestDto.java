package org.ecommercapp.traveldestinationplanner.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequestDto{
    @NotBlank(message = "Username is required")
    private String name;

    @Email(message = "Email is not formatted")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 5, max = 32, message = "password size should be between 5 and 32 digit or character")
    private String password;
}