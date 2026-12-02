package com.mrityunjoy.prodemics.service;

import com.mrityunjoy.prodemics.dto.SchoolClassListPaginated;
import com.mrityunjoy.prodemics.dto.SchoolClassRequest;
import com.mrityunjoy.prodemics.dto.SchoolClassResponse;
import com.mrityunjoy.prodemics.exception.NotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
    public SchoolClassListPaginated findAll(int pageNumber) {
        Pageable pageable = PageRequest.of(pageNumber - 1, 5, Sort.by("createdAt", "id")
                .descending());
        Page<SchoolClass> schoolClassPage = repository.findAll(pageable);
        return new SchoolClassListPaginated(
                schoolClassPage.getContent().stream().map(this::toResponse).toList(), pageNumber,
                schoolClassPage.getTotalPages()
        );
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
