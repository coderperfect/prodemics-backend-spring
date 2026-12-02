package com.mrityunjoy.prodemics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class SchoolClassListPaginated {
    private List<SchoolClassResponse> schoolClasses;
    private int currentPage;
    private int totalPages;
}
