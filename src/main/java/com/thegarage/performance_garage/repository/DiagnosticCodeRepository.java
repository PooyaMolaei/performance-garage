package com.thegarage.performance_garage.repository;

import com.thegarage.performance_garage.model.DiagnosticCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiagnosticCodeRepository extends JpaRepository<DiagnosticCode, Long> {
}
