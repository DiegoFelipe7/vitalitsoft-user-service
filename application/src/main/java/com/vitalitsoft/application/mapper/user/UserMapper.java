package com.vitalitsoft.application.mapper.user;


import com.vitalitsoft.application.dto.user.request.UserRequest;
import com.vitalitsoft.application.dto.user.response.UserResponse;
import com.vitalitsoft.domain.user.UserModel;

public class UserMapper {

    private UserMapper() {
        throw new IllegalStateException("Utility class");
    }


    public static UserModel toUserModel(UserRequest request) {
        return UserModel.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .phoneNumber(request.getPhoneNumber())
                .build();
    }

    public static UserResponse toResponse(UserModel userModel) {
        return UserResponse.builder()
                .id(userModel.getId())
                .firstName(userModel.getFirstName())
                .lastName(userModel.getLastName())
                .email(userModel.getEmail())
                .phoneNumber(userModel.getPhoneNumber())
                .searchKey(userModel.getSearchKey())
                .avatarUrl(userModel.getAvatarUrl())
                .birthDate(userModel.getBirthDate())
                .userId(userModel.getUserId())
                .createdAt(userModel.getCreatedAt())
                .updatedAt(userModel.getUpdatedAt())
                .build();
    }
}
