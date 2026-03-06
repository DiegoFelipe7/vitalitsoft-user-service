package com.vitalitsoft.domain.patient.model;

import com.vitalitsoft.domain.shared.enums.Blood;
import lombok.*;

import java.util.List;

@Getter
@With
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class MedicalInfoModel {
    private Blood bloodType;
    private boolean hasAllergies;
    private List<AllergiesModel> allergies;
    private boolean hasChronicDiseases;
    private List<ChronicDiseaseModel> chronicDiseases;
    private boolean hasDisabilities;
    private List<DisabilityModel> disabilities;
    private String notes;
}
