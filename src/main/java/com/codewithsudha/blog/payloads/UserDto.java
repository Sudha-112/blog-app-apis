package com.codewithsudha.blog.payloads;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserDto {  // data transfer

    private int id;


    @NotEmpty
    @Size(min = 4, message = "Username must be minimum of 4 characters")
    private String name;

    @Email(message = "Email address is not valid !!")
    private String email;

    @NotEmpty
    @Size(min = 8, max = 12, message = "Password must be minimum of 8 char and maximum of 12 char")
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*\\W)(?!.* ).{8,12}$",
            message = "Password must contain 1 uppercase, 1 lowercase, 1 number, 1 special character and be 8–16 characters long")

    private String password;

    @NotEmpty
    private String about;
}
