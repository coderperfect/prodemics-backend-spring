package com.mrityunjoy.prodemics.controller;

import com.mrityunjoy.prodemics.dto.SchoolClassListPaginated;
import com.mrityunjoy.prodemics.dto.SchoolClassRequest;
import com.mrityunjoy.prodemics.dto.SchoolClassResponse;
import com.mrityunjoy.prodemics.exception.NotFoundException;
import com.mrityunjoy.prodemics.service.SchoolClassService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequestMapping("/api/classes")
public class SchoolClassController {

    private final SchoolClassService schoolClassService;

    public SchoolClassController(SchoolClassService schoolClassService) {
        this.schoolClassService = schoolClassService;
    }

    @GetMapping
    public SchoolClassListPaginated getAll(@RequestParam(required = false, defaultValue = "1") int pageNumber) {
        log.info("Sending classes for page number - {}", pageNumber);
        return schoolClassService.findAll(pageNumber);
    }

    @PostMapping
    public SchoolClassResponse create(@Valid @RequestBody SchoolClassRequest request) {
        return schoolClassService.create(request);
    }

    @GetMapping("/{id}")
    public SchoolClassResponse getById(@PathVariable Long id) throws NotFoundException {
        return schoolClassService.findById(id);
    }

    @PutMapping("/{id}")
    public SchoolClassResponse update(@PathVariable Long id, @RequestBody SchoolClassRequest request)
            throws NotFoundException {
        return schoolClassService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) throws NotFoundException {
        schoolClassService.deleteById(id);
    }
}
