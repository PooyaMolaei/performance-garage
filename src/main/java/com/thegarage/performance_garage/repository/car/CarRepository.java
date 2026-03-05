package com.thegarage.performance_garage.repository.car;

import com.thegarage.performance_garage.model.car.Car;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    Page<Car> findByMakeIgnoreCase(String make, Pageable pageable);
}
