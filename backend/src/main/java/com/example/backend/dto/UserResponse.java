package com.example.backend.dto;

import com.example.backend.entity.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private String fullName;
    private String bio;
    private String profileImageUrl;
    private Long followersCount;
    private Long followingCount;
    private boolean isFollowing;

    public static UserResponse fromEntity(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .bio(user.getBio())
                .profileImageUrl(user.getProfileImageUrl())
                .build();
    }

    public UserResponse followersCount(Long followersCount) {
        this.followersCount = followersCount;
        return this;
    }

    public UserResponse followingCount(Long followingCount) {
        this.followingCount = followingCount;
        return this;
    }

    public UserResponse isFollowing(boolean isFollowing) {
        this.isFollowing = isFollowing;
        return this;
    }
}
