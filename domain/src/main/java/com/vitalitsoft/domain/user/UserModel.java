package com.vitalitsoft.domain.user;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@With
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class UserModel {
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



    public String getSearchKey() {
        return (firstName + " " + lastName + " " + email + " " + phoneNumber).toLowerCase();
    }
}
