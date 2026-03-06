package com.vitalitsoft.application.dto.user.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class UserResponse {
    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String searchKey;
    private String avatarUrl;
    private String birthDate;
    private UUID userId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
