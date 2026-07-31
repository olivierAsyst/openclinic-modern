package lab.anubis.patient.domain;

import jakarta.persistence.*;
import lab.anubis.common.BaseEntity;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "patients")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Patient extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ElementCollection
    @CollectionTable(name = "visit_documents", joinColumns = @JoinColumn(name = "visit_id"))
    @Column(name = "document_url")
    private List<String> documentUrls = new ArrayList<>();

    private String fhirId = UUID.randomUUID().toString();; // Identifiant FHIR

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String prenom;

    @Column(nullable = false)
    private LocalDate dateNaissance;

    @Enumerated(EnumType.STRING)
    private Sexe sexe;

    private String telephone;
    private String email;

    @Embedded
    private Adresse adresse;

    // ASSURANCE OPTIONNELLE
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "insurance_id")
    private Insurance insurance;   // Peut être null

    private String numeroAssurance;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Visit> visits = new ArrayList<>();

    private boolean deleted = false;
}