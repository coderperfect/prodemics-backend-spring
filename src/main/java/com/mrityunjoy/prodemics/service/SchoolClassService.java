package com.mrityunjoy.prodemics.service;

import java.util.List;

import com.mrityunjoy.prodemics.dto.SchoolClassRequest;
import com.mrityunjoy.prodemics.dto.SchoolClassResponse;
import com.mrityunjoy.prodemics.exception.NotFoundException;
import org.springframework.stereotype.Service;

import com.mrityunjoy.prodemics.model.SchoolClass;
import com.mrityunjoy.prodemics.repository.SchoolClassRepository;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SchoolClassService {

    private final SchoolClassRepository repository;

    public SchoolClassService(SchoolClassRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public SchoolClassResponse create(SchoolClassRequest request) {
        SchoolClass schoolClass = new SchoolClass();
        schoolClass.setName(request.getName());
        schoolClass.setAcademicYear(request.getAcademicYear());

        return toResponse(repository.save(schoolClass));
    }

    @Transactional(readOnly = true)
    public List<SchoolClassResponse> findAll() {
        return repository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public SchoolClassResponse findById(Long id) throws NotFoundException {
        return toResponse(getEntity(id));
    }

    @Transactional
    public SchoolClassResponse update(Long id, SchoolClassRequest request) throws NotFoundException {
        SchoolClass schoolClass = getEntity(id);

        schoolClass.setName(request.getName());
        schoolClass.setAcademicYear(request.getAcademicYear());

        return toResponse(repository.save(schoolClass));
    }

    @Transactional
    public void deleteById(Long id) throws NotFoundException { repository.deleteById(id); }

    private SchoolClass getEntity(Long id) throws NotFoundException {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Class doesn't exist"));
    }

    private SchoolClassResponse toResponse(SchoolClass schoolClass) {
        return new SchoolClassResponse(
                schoolClass.getId(),
                schoolClass.getName(),
                schoolClass.getAcademicYear()
        );
    }
}
