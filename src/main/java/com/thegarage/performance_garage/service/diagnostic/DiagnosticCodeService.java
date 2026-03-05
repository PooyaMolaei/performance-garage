package com.thegarage.performance_garage.service.diagnostic;

import com.thegarage.performance_garage.dto.diagnostic.DiagnosticCodeRequestDTO;
import com.thegarage.performance_garage.dto.diagnostic.DiagnosticCodeResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DiagnosticCodeService {
    DiagnosticCodeResponseDTO createDiagnosticCode(DiagnosticCodeRequestDTO requestDTO);
    Page<DiagnosticCodeResponseDTO> getAllDiagnosticCodes(Pageable pageable);
    DiagnosticCodeResponseDTO updateDiagnosticCode(Long id, DiagnosticCodeRequestDTO requestDTO);
    void deleteDiagnosticCode(Long id);
}
