package com.mrityunjoy.prodemics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SchoolClassResponse {

    private Long id;
    private String name;
    private Integer academicYear;
}
