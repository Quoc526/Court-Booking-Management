package com.example.booking.service.impl;

import com.example.booking.dto.RegisterRequest;
import com.example.booking.dto.UserDTO;
import com.example.booking.entity.User;
import com.example.booking.repository.UserRepository;
import com.example.booking.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserDTO registerUser(RegisterRequest request) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public UserDTO getUserById(Long id) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public List<UserDTO> getAllUsers() {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public UserDTO updateUser(Long id, UserDTO userDTO) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public void deleteUser(Long id) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override
    public User findByEmail(String email) {
        throw new UnsupportedOperationException("Not implemented");
    }
}
