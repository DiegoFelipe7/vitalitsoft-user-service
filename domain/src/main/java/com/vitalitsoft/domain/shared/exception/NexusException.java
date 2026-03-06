package com.vitalitsoft.domain.shared.exception;

import java.io.Serial;

public class NexusException extends CustomException {
    @Serial
    private static final long serialVersionUID = 1L;
    public enum Type {
        LICENCE_ALREADY_EXISTS,
        PROFESSIONAL_PROFILE_NOT_FOUND,
        PATIENT_NOT_FOUND,
        MEDICAL_PROFESSIONAL_NOT_FOUND,
        FILE_NOT_FOUND,
        OTP_BLOCKED,
        OTP_MAX_ATTEMPTS,
        PASSWORD_MISMATCH,
        ACCOUNT_LOCKED,
        UNAUTHORIZED,
        UNAUTHORIZED_ACCESS,
        TOKEN_ALREADY_USED,
        PENDING_VERIFICATION,
        API_KEY_REQUIRED,
        MISSING_AUTH,
        INVALID_AUTH,
        INTERNAL_ERROR
    }

    public NexusException(String message, int httpStatus) {
        super(message, httpStatus);
    }

    public NexusException(String message, String code) {
        super(message, code);
    }

    public NexusException(Type message, int httpStatus) {
        super(message.name(), httpStatus);
    }

    public NexusException(String message, String code, int httpStatus) {
        super(message, code, httpStatus);
    }
}
