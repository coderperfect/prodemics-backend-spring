package com.mrityunjoy.prodemics.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class SchoolClassRequest {

    @NotBlank
    private String name;

    @NotNull
    @Positive
    private Integer academicYear;
}
