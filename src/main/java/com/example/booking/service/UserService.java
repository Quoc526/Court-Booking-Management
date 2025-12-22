package com.example.booking.service;

import com.example.booking.dto.RegisterRequest;
import com.example.booking.dto.UserDTO;
import com.example.booking.entity.User;

import java.util.List;

public interface UserService {

    UserDTO registerUser(RegisterRequest request);

    UserDTO getUserById(Long id);

    List<UserDTO> getAllUsers();

    UserDTO updateUser(Long id, UserDTO userDTO);

    void deleteUser(Long id);

    User findByEmail(String email);
}
