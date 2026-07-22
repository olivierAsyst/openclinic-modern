package lab.anubis.patient.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lab.anubis.common.BaseEntity;
import lombok.*;

@Entity
@Table(name = "insurances")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Insurance extends BaseEntity {
    @Id
    @GeneratedValue
    private Long id;
    private String nom;           // ex: "RAM", "Mutuelle XYZ"
    private String type;          // PUBLIC, PRIVEE, COMMUNAUTAIRE
    private String code;
}