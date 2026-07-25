package lab.anubis.patient.repository;

import lab.anubis.patient.domain.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    Page<Patient> findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(String nom, String prenom, Pageable pageable);

    Page<Patient> findByDeletedFalse(Pageable pageable);

    Optional<Patient> findByFhirId(String fhirId);

    List<Patient> findByNomContainingIgnoreCase(String nom);

    List<Patient> findByDeletedFalse();
}
