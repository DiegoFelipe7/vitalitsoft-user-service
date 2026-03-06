package com.vitalitsoft.domain.patient.model;

import lombok.*;

@Getter
@With
@AllArgsConstructor
@NoArgsConstructor
@Builder(toBuilder = true)
public class PersonalInfoModel {
    private String firstName;
    private String lastName;
    private String email;
    private String documentType;
    private String documentNumber;
    private String phoneNumber;
    private String dateOfBirth;
    private String address;
    private String city;
    private String country;
    private String postalCode;
}
