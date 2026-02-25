package com.thegarage.performance_garage.service;

import com.thegarage.performance_garage.model.EngineSpec;
import com.thegarage.performance_garage.repository.CarRepository;
import com.thegarage.performance_garage.repository.DiagnosticCodeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.thegarage.performance_garage.model.DiagnosticCode;
import com.thegarage.performance_garage.model.Car;

/*
seprate directories for each service
 */
@Service
public class GarageService {
    private final CarRepository carRepository;
    private final DiagnosticCodeRepository diagnosticCodeRepository;

    public GarageService(CarRepository carRepository, DiagnosticCodeRepository diagnosticCodeRepository) {
        this.carRepository = carRepository;
        this.diagnosticCodeRepository = diagnosticCodeRepository;
    }

    @Transactional
    public DiagnosticCode addCodeToCar(Long carId, DiagnosticCode code) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Cannot add code: Car not found with ID: " + carId));
        code.setCar(car);
        return diagnosticCodeRepository.save(code);
    }


    @Transactional
    public Car swapEngine(Long carId, EngineSpec newEngine) {
        Car car = carRepository.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found with ID: " + carId));

        car.setEngineSpec(newEngine);
        newEngine.setCar(car);

        return carRepository.save(car);
    }

}
