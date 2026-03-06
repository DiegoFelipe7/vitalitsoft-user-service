package com.vitalitsoft.domain.patient.model;


import com.vitalitsoft.domain.shared.enums.DisabilityLevel;
import com.vitalitsoft.domain.shared.enums.DisabilityType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@With
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class DisabilityModel {
    private DisabilityType type;
    private String description;
    private DisabilityLevel level;
    private boolean requiresAssistance;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
