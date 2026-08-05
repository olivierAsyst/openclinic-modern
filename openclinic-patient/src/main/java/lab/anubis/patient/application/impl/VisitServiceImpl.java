package lab.anubis.patient.application.impl;

import jakarta.transaction.Transactional;
import lab.anubis.common.PageResponse;
import lab.anubis.common.exceptions.ResourceNotFoundException;
import lab.anubis.patient.application.VisitService;
import lab.anubis.patient.domain.Patient;
import lab.anubis.patient.domain.Visit;
import lab.anubis.patient.dto.VisitRequest;
import lab.anubis.patient.dto.VisitResponse;
import lab.anubis.patient.mapper.VisitMapper;
import lab.anubis.patient.repository.PatientRepository;
import lab.anubis.patient.repository.VisitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class VisitServiceImpl implements VisitService {

    private final VisitRepository visitRepository;
    private final PatientRepository patientRepository;
    private final VisitMapper visitMapper;

    @Override
    public VisitResponse create(VisitRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient non trouvé avec id: " + request.getPatientId()));

        Visit visit = visitMapper.toEntity(request);
        visit.setPatient(patient);
        visit.setDeleted(false);

        if (request.getDocumentUrls() != null) {
            visit.setDocumentUrls(request.getDocumentUrls());
        }

        Visit saved = visitRepository.save(visit);
        return visitMapper.toResponse(saved);
    }

    @Override
    public VisitResponse update(String id, VisitRequest request) {
        Visit visit = visitRepository.findById(Long.valueOf(id))
                .orElseThrow(() -> new ResourceNotFoundException("Visite non trouvée avec id: " + id));

        visitMapper.updateEntity(visit, request);

        // Si le patient change
        if (request.getPatientId() != null && !request.getPatientId().equals(visit.getPatient().getId())) {
            Patient patient = patientRepository.findById(request.getPatientId())
                    .orElseThrow(() -> new ResourceNotFoundException("Patient non trouvé"));
            visit.setPatient(patient);
        }

        if (request.getDocumentUrls() != null) {
            visit.setDocumentUrls(request.getDocumentUrls());
        }

        Visit saved = visitRepository.save(visit);
        return visitMapper.toResponse(saved);
    }

    @Override
    public PageResponse<VisitResponse> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("dateVisite").descending());
        Page<Visit> visitPage = visitRepository.findByDeletedFalse(pageable);
        return PageResponse.of(visitPage.map(visitMapper::toResponse));
    }

    @Override
    public VisitResponse findById(String id) {
        Visit visit = visitRepository.findById(Long.valueOf(id))
                .orElseThrow(() -> new ResourceNotFoundException("Visite non trouvée avec id: " + id));
        return visitMapper.toResponse(visit);
    }

    @Override
    public void delete(String id) {
        Visit visit = visitRepository.findById(Long.valueOf(id))
                .orElseThrow(() -> new ResourceNotFoundException("Visite non trouvée avec id: " + id));
        visit.setDeleted(true);
        visitRepository.save(visit);
    }

    @Override
    public VisitResponse addDocuments(String visitId, List<String> documentUrls) {
        Visit visit = visitRepository.findById(Long.valueOf(visitId))
                .orElseThrow(() -> new ResourceNotFoundException("Visite non trouvée"));

        if (visit.getDocumentUrls() == null) {
            visit.setDocumentUrls(new ArrayList<>());
        }
        visit.getDocumentUrls().addAll(documentUrls);

        Visit saved = visitRepository.save(visit);
        return visitMapper.toResponse(saved);
    }

    @Override
    public VisitResponse removeDocument(String visitId, String documentUrl) {
        Visit visit = visitRepository.findById(Long.valueOf(visitId))
                .orElseThrow(() -> new ResourceNotFoundException("Visite non trouvée"));

        if (visit.getDocumentUrls() != null) {
            visit.getDocumentUrls().remove(documentUrl);
        }

        Visit saved = visitRepository.save(visit);
        return visitMapper.toResponse(saved);
    }
}
