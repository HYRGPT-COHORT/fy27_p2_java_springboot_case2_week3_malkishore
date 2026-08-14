package com.deloitte.issuetracker.user.service;

import com.deloitte.issuetracker.user.dto.LoginRequestDTO;
import com.deloitte.issuetracker.user.dto.UserRequestDTO;
import com.deloitte.issuetracker.user.dto.UserResponseDTO;
import com.deloitte.issuetracker.user.entity.User;
import com.deloitte.issuetracker.user.exception.UserNotFoundException;
import com.deloitte.issuetracker.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RestTemplate restTemplate;

    @Value("${issue-service.base-url}")
    private String issueServiceBaseUrl;

    public UserServiceImpl(UserRepository userRepository, RestTemplate restTemplate) {
        this.userRepository = userRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    public UserResponseDTO createUser(UserRequestDTO requestDTO) {
        User user = new User();
        user.setName(requestDTO.getName());
        user.setEmail(requestDTO.getEmail());
        user.setPassword(requestDTO.getPassword());
        user.setProfile(requestDTO.getProfile());
        user.setRole(requestDTO.getRole());

        User saved = userRepository.save(user);
        return toResponse(saved, "Your account is created successfully");
    }

    @Override
    public UserResponseDTO login(LoginRequestDTO loginRequestDTO) {
        User user = userRepository.findByEmail(loginRequestDTO.getEmail())
                .orElseThrow(() -> new UserNotFoundException("Invalid email or password"));

        if (!user.getPassword().equals(loginRequestDTO.getPassword())) {
            throw new UserNotFoundException("Invalid email or password");
        }

        return toResponse(user, "Login successful");
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(user -> toResponse(user, null))
                .toList();
    }

    @Override
    public UserResponseDTO getUserById(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        return toResponse(user, null);
    }

    @Override
    public Object getIssuesByUserId(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        String url = issueServiceBaseUrl + "/api/issues/assignee/" + userId;
        return restTemplate.getForObject(url, Object.class);
    }

    @Override
    public Object getIssuesByUsername(String username) {
        User user = userRepository.findByName(username)
                .orElseThrow(() -> new UserNotFoundException("User not found with name: " + username));
        String url = issueServiceBaseUrl + "/api/issues/assignee/" + user.getUserId();
        return restTemplate.getForObject(url, Object.class);
    }

    private UserResponseDTO toResponse(User user, String message) {
        return new UserResponseDTO(
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getProfile(),
                user.getRole(),
                message
        );
    }
}
