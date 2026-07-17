package lab.anubis.patient.mapper;

import lab.anubis.patient.domain.Patient;
import lab.anubis.patient.dto.PatientRequest;
import lab.anubis.patient.dto.PatientResponse;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.context.annotation.Primary;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
@Primary
public interface PatientMapper {

    Patient toEntity(PatientRequest request);

    PatientResponse toResponse(Patient patient);

    void updateEntity(@MappingTarget Patient patient, PatientRequest request);
}
