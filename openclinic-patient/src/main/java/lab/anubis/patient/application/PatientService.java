package lab.anubis.patient.application;

import lab.anubis.common.BasicService;
import lab.anubis.common.PageResponse;
import lab.anubis.patient.dto.PatientRequest;
import lab.anubis.patient.dto.PatientResponse;

public interface PatientService extends BasicService<PatientRequest, PatientResponse> {
    PageResponse<PatientResponse> findAllV2(int page, int size, String search);
}