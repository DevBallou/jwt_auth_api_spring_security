package org.example.jwtauthapi.dtos;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for user registration")
public class RegisterUserDto {
    @NotBlank(message = "Name is required")
    @Size(max = 50)
    @Schema(description = "User's name", example = "John Doe")
    private String fullName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 150)
    @Schema(description = "User's email address", example = "john.doe@example.com")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 100, message = "Password must be at least 6 characters long")
    @Schema(description = "User's password (min 8 characters)", example = "mySecretPassword1!")
    private String password;

    @NotBlank(message = "Password Confirmation is required")
    @Size(min = 8, max = 100, message = "Password Confirmation must be at least 8 characters")
    private String passwordConfirmation;

    @Pattern(
            regexp = "^\\+?[1-9]\\d{7,14}$",
            message = "Invalid phone number"
    )
    private String phone;
}
