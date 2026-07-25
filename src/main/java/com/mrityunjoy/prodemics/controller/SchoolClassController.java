package com.mrityunjoy.prodemics.controller;

import java.util.List;

import com.mrityunjoy.prodemics.exception.NotFoundException;
import com.mrityunjoy.prodemics.service.SchoolClassService;
import org.springframework.web.bind.annotation.*;

import com.mrityunjoy.prodemics.model.SchoolClass;

@RestController
@RequestMapping("/api/classes")
public class SchoolClassController {

    private final SchoolClassService schoolClassService;

    public SchoolClassController(SchoolClassService schoolClassService) {
        this.schoolClassService = schoolClassService;
    }

    @GetMapping
    public List<SchoolClass> getAll() {
        return schoolClassService.findAll();
    }

    @PostMapping
    public SchoolClass create(@RequestBody SchoolClass schoolClass) {
        return schoolClassService.save(schoolClass);
    }

    @GetMapping("/{id}")
    public SchoolClass getById(@PathVariable Long id) throws NotFoundException {
        return schoolClassService.findById(id);
    }

    @PutMapping("/{id}")
    public SchoolClass update(@PathVariable Long id, @RequestBody SchoolClass schoolClass) throws NotFoundException {
        SchoolClass existingClass = schoolClassService.findById(id);

        existingClass.setName(schoolClass.getName());
        existingClass.setAcademicYear(schoolClass.getAcademicYear());

        return schoolClassService.save(existingClass);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) throws NotFoundException {
        SchoolClass existingClass = schoolClassService.findById(id);

        schoolClassService.deleteById(id);
    }
}
