package com.deloitte.issuetracker.user.service;

import com.deloitte.issuetracker.user.dto.LoginRequestDTO;
import com.deloitte.issuetracker.user.dto.UserRequestDTO;
import com.deloitte.issuetracker.user.dto.UserResponseDTO;

import java.util.List;

public interface UserService {

    UserResponseDTO createUser(UserRequestDTO requestDTO);

    UserResponseDTO login(LoginRequestDTO loginRequestDTO);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long userId);

    Object getIssuesByUserId(Long userId);

    Object getIssuesByUsername(String username);
}
