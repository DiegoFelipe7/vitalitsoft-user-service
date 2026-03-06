package com.vitalitsoft.domain.patient.model;

import com.vitalitsoft.domain.shared.enums.ChronicDiseaseStatus;
import lombok.*;

import java.time.LocalDate;

@Getter
@With
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class ChronicDiseaseModel {

    private String name;
    private String description;
    private LocalDate diagnosedAt;
    private ChronicDiseaseStatus status;
}
