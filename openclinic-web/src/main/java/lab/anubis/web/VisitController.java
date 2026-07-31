package lab.anubis.web;

import jakarta.validation.Valid;
import lab.anubis.common.ApiResponse;
import lab.anubis.common.PageResponse;
import lab.anubis.patient.application.VisitService;
import lab.anubis.patient.dto.VisitRequest;
import lab.anubis.patient.dto.VisitResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/visits")
@RequiredArgsConstructor
public class VisitController {

    private final VisitService visitService;

    @PostMapping
    public ResponseEntity<ApiResponse<VisitResponse>> create(@Valid @RequestBody VisitRequest request){
        VisitResponse response = visitService.create(request);
        return new ResponseEntity<>(ApiResponse.success(response, "Visite créée avec succès"), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<VisitResponse>> update(@PathVariable String id,
                                                             @Valid @RequestBody VisitRequest request) {
        VisitResponse response = visitService.update(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Visite mise à jour"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<VisitResponse>>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        PageResponse<VisitResponse> response = visitService.findAll(page, size);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<VisitResponse>> findById(@PathVariable String id) {
        VisitResponse response = visitService.findById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        visitService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Visite supprimée (logique)"));
    }
}
