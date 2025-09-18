package br.com.taskmanager.dto;

import lombok.Data;

@Data
public class ProfileResponseDTO {
    private Long id;
    private String name;
    private String description;
}