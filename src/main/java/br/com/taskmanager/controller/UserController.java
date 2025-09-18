package br.com.taskmanager.controller;

import br.com.taskmanager.domain.User;
import br.com.taskmanager.dto.UserCreateDTO;
import br.com.taskmanager.dto.UserResponseDTO;
import br.com.taskmanager.dto.UserUpdateDTO;
import br.com.taskmanager.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
public class UserController {

    private final UserService userService;
    private final ModelMapper modelMapper;

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserCreateDTO dto) {
        User user = userService.createUser(dto);
        UserResponseDTO response = modelMapper.map(user, UserResponseDTO.class);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateDTO dto) {
        User user = userService.updateUser(id, dto);
        UserResponseDTO response = modelMapper.map(user, UserResponseDTO.class);
        return ResponseEntity.ok(response);
    }
}