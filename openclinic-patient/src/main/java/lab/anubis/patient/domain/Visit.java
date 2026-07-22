package lab.anubis.patient.domain;

import jakarta.persistence.*;
import lab.anubis.common.BaseEntity;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "visits")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Visit extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @Column(nullable = false)
    private LocalDate dateVisite;

    @Column(columnDefinition = "TEXT")
    private String motif;

    @Column(columnDefinition = "TEXT")
    private String diagnostic;   // ICD-10 ou SNOMED

    @Column(columnDefinition = "TEXT")
    private String observations;

    @ElementCollection
    private List<String> documentUrls = new ArrayList<>();

    private String praticienId;
}
