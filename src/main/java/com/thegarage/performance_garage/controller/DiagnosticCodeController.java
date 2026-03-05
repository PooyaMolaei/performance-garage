package com.thegarage.performance_garage.controller;

import com.thegarage.performance_garage.dto.diagnostic.DiagnosticCodeRequestDTO;
import com.thegarage.performance_garage.dto.diagnostic.DiagnosticCodeResponseDTO;
import com.thegarage.performance_garage.service.diagnostic.DiagnosticCodeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/diagnostics")
@RequiredArgsConstructor
public class DiagnosticCodeController {

    private final DiagnosticCodeService diagnosticService;

    @PostMapping
    public ResponseEntity<DiagnosticCodeResponseDTO> createDiagnosticCode(
            @Valid @RequestBody DiagnosticCodeRequestDTO requestDTO) {
        DiagnosticCodeResponseDTO response = diagnosticService.createDiagnosticCode(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<DiagnosticCodeResponseDTO>> getAllCodes(Pageable pageable) {
        return ResponseEntity.ok(diagnosticService.getAllDiagnosticCodes(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DiagnosticCodeResponseDTO> updateDiagnosticCode(
            @PathVariable Long id,
            @Valid @RequestBody DiagnosticCodeRequestDTO requestDTO) {
        return ResponseEntity.ok(diagnosticService.updateDiagnosticCode(id, requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDiagnosticCode(@PathVariable Long id) {
        diagnosticService.deleteDiagnosticCode(id);
        return ResponseEntity.noContent().build();
    }
}