package com.vitalitsoft.infrastructure.entry.points.api.config;

import com.vitalitsoft.application.usecase.user.*;
import com.vitalitsoft.domain.user.gateways.UserRepository;
import com.vitalitsoft.domain.s3.gateway.S3Repository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseUserConfig {
    @Bean
    public CreateUserUseCase createUserUseCase(UserRepository userRepository) {
        return new CreateUserUseCase(userRepository);
    }

    @Bean
    public GetUserByIdUseCase getUserByIdUseCase(UserRepository userRepository) {
        return new GetUserByIdUseCase(userRepository);
    }

    @Bean
    public GetAllUsersUseCase getAllUsersUseCase(UserRepository userRepository) {
        return new GetAllUsersUseCase(userRepository);
    }

    @Bean
    public UpdateUserUseCase updateUserUseCase(UserRepository userRepository) {
        return new UpdateUserUseCase(userRepository);
    }

    @Bean
    public UpdateUserAvatarUseCase updateUserAvatarUseCase(UserRepository userRepository, S3Repository s3Repository) {
        return new UpdateUserAvatarUseCase(userRepository, s3Repository);
    }
}
