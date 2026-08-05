package lab.anubis.patient.mapper;

import lab.anubis.patient.domain.Visit;
import lab.anubis.patient.dto.VisitRequest;
import lab.anubis.patient.dto.VisitResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface VisitMapper {

//    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "patient", ignore = true)
    Visit toEntity(VisitRequest request);

//    @Mapping(source = "patient.id", target = "patientId")
//    @Mapping(source = "patient.nom", target = "patientNom")
//    @Mapping(source = "patient.prenom", target = "patientPrenom")
    VisitResponse toResponse(Visit visit);

//    @Mapping(target = "id", ignore = true)
//    @Mapping(target = "patient", ignore = true)
    void updateEntity(@MappingTarget Visit visit, VisitRequest request);
}
