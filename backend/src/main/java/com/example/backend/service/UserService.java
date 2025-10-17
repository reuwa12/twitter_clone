package com.example.backend.service;

import com.example.backend.dto.UserDto;
import com.example.backend.dto.UserResponse;
import com.example.backend.entity.User;
import com.example.backend.exception.ResourceNotFoundException;
import com.example.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {

    private final UserRepository userRepository;

    private User getCurrentUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails ud) {
            return userRepository.findByUsername(ud.getUsername())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        }
        throw new ResourceNotFoundException("Invalid authentication principal");
    }

    public UserDto getMyProfile() {
        User currentUser = getCurrentUser();
        return UserDto.fromEntity(currentUser);
    }

    public UserDto getUserProfile(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        User currentUser = getCurrentUser();

        // 만약 팔로우 여부가 필요하면 followService 등을 호출해서 계산
        boolean isFollowing = false;

        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .bio(user.getBio())
                .profileImageUrl(user.getProfileImageUrl())
                .build();
    }

    public UserDto updateProfile(String fullName, String bio, String profileImageUrl) {
        User currentUser = getCurrentUser();

        currentUser.setFullName(fullName);
        currentUser.setBio(bio);
        currentUser.setProfileImageUrl(profileImageUrl);

        User saved = userRepository.save(currentUser);
        return UserDto.fromEntity(saved);
    }
    public UserResponse getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return UserResponse.fromEntity(user);
    }

}
