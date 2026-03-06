package com.vitalitsoft.domain.patient.model;

import lombok.*;
@Getter
@With
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class AllergiesModel {
    private String substance;
    private String reaction;
    private String criticized;
    private String notes;
}
