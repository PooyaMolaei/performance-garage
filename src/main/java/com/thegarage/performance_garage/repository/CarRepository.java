package com.thegarage.performance_garage.repository;

import com.thegarage.performance_garage.model.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/*
seprate directories for each repository
 */

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByMakeIgnoreCase(String make);
}
