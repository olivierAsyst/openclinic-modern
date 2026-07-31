package lab.anubis.patient.repository;

import lab.anubis.patient.domain.Visit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VisitRepository extends JpaRepository<Visit, Long> {
    Page<Visit> findByDeletedFalse(Pageable pageable);

    Page<Visit> findByPatientIdAndDeletedFalse(Long patientId, Pageable pageable);
}
