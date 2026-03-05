package com.thegarage.performance_garage.service.diagnostic;

import com.thegarage.performance_garage.dto.diagnostic.DiagnosticCodeRequestDTO;
import com.thegarage.performance_garage.dto.diagnostic.DiagnosticCodeResponseDTO;
import com.thegarage.performance_garage.model.diagnostic.DiagnosticCode;
import com.thegarage.performance_garage.repository.diagnostic.DiagnosticCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DiagnosticCodeServiceImpl implements DiagnosticCodeService {

    private final DiagnosticCodeRepository repository;

    @Override
    public DiagnosticCodeResponseDTO createDiagnosticCode(DiagnosticCodeRequestDTO requestDTO) {
        DiagnosticCode code = new DiagnosticCode();
        code.setCode(requestDTO.getCode());
        code.setDescription(requestDTO.getDescription());

        DiagnosticCode savedCode = repository.save(code);
        return mapToResponseDTO(savedCode);
    }

    @Override
    public Page<DiagnosticCodeResponseDTO> getAllDiagnosticCodes(Pageable pageable) {
        return repository.findAll(pageable).map(this::mapToResponseDTO);
    }

    @Override
    public DiagnosticCodeResponseDTO updateDiagnosticCode(Long id, DiagnosticCodeRequestDTO requestDTO) {
        DiagnosticCode existingCode = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Diagnostic Code not found"));

        existingCode.setCode(requestDTO.getCode());
        existingCode.setDescription(requestDTO.getDescription());

        DiagnosticCode updatedCode = repository.save(existingCode);
        return mapToResponseDTO(updatedCode);
    }

    @Override
    public void deleteDiagnosticCode(Long id) {
        repository.deleteById(id);
    }

    private DiagnosticCodeResponseDTO mapToResponseDTO(DiagnosticCode code) {
        DiagnosticCodeResponseDTO dto = new DiagnosticCodeResponseDTO();
        dto.setId(code.getId());
        dto.setCode(code.getCode());
        dto.setDescription(code.getDescription());
        return dto;
    }
}