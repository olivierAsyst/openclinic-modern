package lab.anubis.patient.dto;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitRequest {
    @NotNull(message = "L'identifiant du patient est obligatoire")
    private Long patientId;

    @NotNull(message = "La date de la visite est obligatoire")
    private LocalDateTime dateVisite;

    private String motif;
    private String diagnostic;
    private String observations;
    private String praticienId;
    private String prescription;
    private List<String> documentUrls;
}
