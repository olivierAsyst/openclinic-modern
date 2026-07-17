package lab.anubis.patient.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientRequest {
    @NotBlank
    private String nom;

    @NotBlank
    private String prenom;

    private LocalDate dateNaissance;
    private String sexe; // MASCULIN, FEMININ, AUTRE
    private String telephone;
    private String email;
    private AdresseDto adresse;
    private Long insuranceId; // Optionnel
    private String numeroAssurance;
}