package lab.anubis.patient.dto;


import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VisitResponse {
    private Long id;
    private Long patientId;
    private String patientNom;
    private String patientPrenom;
    private LocalDateTime dateVisite;
    private String motif;
    private String diagnostic;
    private String observations;
    private String praticienId;
    private String prescription;
    private List<String> documentUrls;
    private LocalDateTime createdAt;
    private String createdBy;
}
