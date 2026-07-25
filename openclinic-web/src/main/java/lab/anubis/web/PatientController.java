package lab.anubis.web;

import lab.anubis.common.ApiResponse;
import lab.anubis.common.PageResponse;
import lab.anubis.patient.application.PatientService;
import lab.anubis.patient.dto.PatientRequest;
import lab.anubis.patient.dto.PatientResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<ApiResponse<PatientResponse>> create(@RequestBody PatientRequest request) {
        PatientResponse response = patientService.create(request);
        return new ResponseEntity<>(ApiResponse.<PatientResponse>builder().data(response).build(), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponse>> update(@PathVariable String id,
                                                  @RequestBody PatientRequest request) {
        PatientResponse response = patientService.update(id, request);
        return ResponseEntity.ok(ApiResponse.<PatientResponse>builder().data(response).build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<PatientResponse>>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search
            ) {
        PageResponse<PatientResponse> response = patientService.findAllV2(page, size, search);
        return ResponseEntity.ok(ApiResponse.<PageResponse<PatientResponse>>builder().data(response).build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PatientResponse>> findById(@PathVariable String id) {
        PatientResponse response = patientService.findById(id);
        return ResponseEntity.ok(ApiResponse.<PatientResponse>builder().data(response).build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        patientService.delete(id);
        return ResponseEntity.noContent().build();
    }
}