package lab.anubis.patient.dto;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientResponse {
    private Long id;
    private String fhirId;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;
    private String sexe;
    private String telephone;
    private String email;
    private AdresseDto adresse;
    private String insuranceNom;
    private String numeroAssurance;
    private LocalDateTime createdAt;
    private String createdBy;
}