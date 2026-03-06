package com.vitalitsoft.domain.s3;

import lombok.Builder;

@Builder(toBuilder = true)
public record FileUploadModel(
        String fileName,
        String contentType,
        long size,
        byte[] content
) {
}
