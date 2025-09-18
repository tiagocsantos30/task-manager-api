package br.com.taskmanager.dto;

import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class UserUpdateDTO {
    @Email
    private String email;
    private String firstName;
    private String lastName;
}