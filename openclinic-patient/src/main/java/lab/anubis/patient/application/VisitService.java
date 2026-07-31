package lab.anubis.patient.application;

import lab.anubis.common.BasicService;
import lab.anubis.patient.dto.VisitRequest;
import lab.anubis.patient.dto.VisitResponse;

import java.util.List;

public interface VisitService extends BasicService<VisitRequest, VisitResponse> {
    VisitResponse addDocuments(String visitId, List<String> documentUrls);
    VisitResponse removeDocument(String visitId, String documentUrl);
}
