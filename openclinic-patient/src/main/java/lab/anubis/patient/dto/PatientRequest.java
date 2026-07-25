package lab.anubis.patient.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientRequest {

    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 100)
    private String nom;

    @NotBlank(message = "Le prénom est obligatoire")
    @Size(min = 2, max = 100)
    private String prenom;

    @Past(message = "La date de naissance doit être dans le passé")
    private LocalDate dateNaissance;

    @NotNull
    private String sexe; // MASCULIN, FEMININ, AUTRE

    @Pattern(regexp = "^\\+?\\d{8,15}$", message = "Format téléphone invalide")
    private String telephone;

    @Email
    private String email;

    private AdresseDto adresse;

    private Long insuranceId;        // Optionnel
    private String numeroAssurance;  // Optionnel
}