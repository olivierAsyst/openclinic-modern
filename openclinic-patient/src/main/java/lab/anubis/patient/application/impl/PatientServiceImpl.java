package lab.anubis.patient.application.impl;

import jakarta.persistence.EntityNotFoundException;
import lab.anubis.common.PageResponse;
import lab.anubis.patient.application.PatientService;
import lab.anubis.patient.domain.Patient;
import lab.anubis.patient.dto.PatientRequest;
import lab.anubis.patient.dto.PatientResponse;
import lab.anubis.patient.mapper.PatientMapper;
import lab.anubis.patient.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repository;
    private final PatientMapper mapper;

    @Override
    public PatientResponse create(PatientRequest request) {
        Patient patient = mapper.toEntity(request);
        patient.setDeleted(false);
        Patient saved = repository.save(patient);
        return mapper.toResponse(saved);
    }

    @Override
    public PatientResponse update(String id, PatientRequest request) {
        Patient patient = repository.findById(Long.valueOf(id))
                .orElseThrow(() -> new EntityNotFoundException("Patient non trouvé avec id: " + id));

        mapper.updateEntity(patient, request);
        Patient saved = repository.save(patient);
        return mapper.toResponse(saved);
    }

    @Override
    public PageResponse<PatientResponse> findAll(int page, int size) {
        return null;
    }

    @Override
    public PageResponse<PatientResponse> findAllV2(int page, int size, String search) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());

        Page<Patient> patientPage;
        if (search != null && !search.trim().isEmpty()) {
            patientPage = repository.findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(search, search, pageable);
        } else {
            patientPage = repository.findByDeletedFalse(pageable);
        }

        return PageResponse.of(patientPage.map(mapper::toResponse));
    }

    @Override
    public PatientResponse findById(String id) {
        Patient patient = repository.findById(Long.valueOf(id))
                .orElseThrow(() -> new EntityNotFoundException("Patient non trouvé avec id: " + id));
        return mapper.toResponse(patient);
    }

    @Override
    public void delete(String id) {
        Patient patient = repository.findById(Long.valueOf(id))
                .orElseThrow(() -> new EntityNotFoundException("Patient non trouvé avec id: " + id));
        patient.setDeleted(true);
        repository.save(patient);
    }
}