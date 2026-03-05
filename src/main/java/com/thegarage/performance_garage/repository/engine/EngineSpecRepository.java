package com.thegarage.performance_garage.repository.engine;

import com.thegarage.performance_garage.model.engine.EngineSpec;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EngineSpecRepository extends JpaRepository<EngineSpec, Long> {
}
