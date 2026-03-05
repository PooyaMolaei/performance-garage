package com.thegarage.performance_garage.repository.diagnostic;

import com.thegarage.performance_garage.model.diagnostic.DiagnosticCode;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiagnosticCodeRepository extends JpaRepository<DiagnosticCode, Long> {
    Page<DiagnosticCode> findByCodeContainingIgnoreCase(String code, Pageable pageable);
}
