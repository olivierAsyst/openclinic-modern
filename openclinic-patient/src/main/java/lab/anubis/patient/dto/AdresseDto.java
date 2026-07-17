package lab.anubis.patient.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdresseDto {
    private String rue;
    private String ville;
    private String pays;
    private String codePostal;
}