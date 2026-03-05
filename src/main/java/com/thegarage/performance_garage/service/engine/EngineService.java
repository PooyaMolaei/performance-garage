package com.thegarage.performance_garage.service.engine;

import com.thegarage.performance_garage.model.car.Car;
import com.thegarage.performance_garage.model.engine.EngineSpec;
import com.thegarage.performance_garage.repository.car.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EngineService {

    private final CarRepository carRepository;

    @Transactional
    public Car swapEngine(Long carId, EngineSpec newEngine) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found with ID: " + carId));

        car.setEngineSpec(newEngine);
        newEngine.setCar(car);

        return carRepository.save(car);
    }
}