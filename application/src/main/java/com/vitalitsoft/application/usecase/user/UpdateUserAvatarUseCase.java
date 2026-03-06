package com.vitalitsoft.application.usecase.user;


import com.vitalitsoft.domain.s3.FileUploadModel;
import com.vitalitsoft.domain.s3.gateway.S3Repository;
import com.vitalitsoft.domain.user.UserModel;
import com.vitalitsoft.domain.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.UUID;
import java.util.function.BiFunction;


@RequiredArgsConstructor
public class UpdateUserAvatarUseCase implements BiFunction<UUID, FileUploadModel, Mono<String>> {

    private final UserRepository userRepository;
    private final S3Repository s3Repository;

    @Override
    public Mono<String> apply(UUID userId, FileUploadModel file) {
        return userRepository.findById(userId)
                .flatMap(user ->
                        deletePreviousAvatarIfExists(user).then(uploadAndUpdateAvatar(user, file))
                );
    }


    private Mono<Void> deletePreviousAvatarIfExists(UserModel user) {
        if (user.getAvatarUrl() == null || user.getAvatarUrl().isBlank()) {
            return Mono.empty();
        }
        return s3Repository.deleteFile(user.getAvatarUrl()).then();
    }

    private Mono<String> uploadAndUpdateAvatar(UserModel user, FileUploadModel file) {
        String objectKey = buildAvatarKey(file.fileName());

        return s3Repository.uploadUserAvatar(objectKey, file.content())
                .then(Mono.defer(() -> {
                    UserModel userModel = user.withAvatarUrl(objectKey);
                    return userRepository.save(userModel);
                }))
                .flatMap(savedUser ->
                        s3Repository.generatePresignedUrl(
                                savedUser.getAvatarUrl(),
                                Duration.ofHours(2)
                        )
                );
    }


    private String buildAvatarKey(String originalFileName) {
        String safeFileName = originalFileName
                .toLowerCase()
                .replaceAll("\\s+", "-")
                .replaceAll("[^a-z0-9.\\-]", "");

        return String.format(
                "avatars/%s-%s",
                UUID.randomUUID(),
                safeFileName
        );
    }

}
