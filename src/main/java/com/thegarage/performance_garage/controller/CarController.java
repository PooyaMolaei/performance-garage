package com.thegarage.performance_garage.controller;

import com.thegarage.performance_garage.model.Car;
import com.thegarage.performance_garage.model.DiagnosticCode;
import com.thegarage.performance_garage.model.EngineSpec;
import com.thegarage.performance_garage.repository.CarRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.thegarage.performance_garage.service.GarageService;

@RestController
@RequestMapping("/api/cars")
public class CarController {
    private final CarRepository carRepository;
    private final GarageService garageService;

    public CarController(CarRepository carRepository, GarageService garageService) {
        this.carRepository = carRepository;
        this.garageService = garageService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Car addCar(@RequestBody Car newCar) {
        return carRepository.save(newCar);
    }

    @GetMapping
    public Iterable<Car> getCars(@RequestParam(required = false) String make) {
        if (make != null) {
            return carRepository.findByMakeIgnoreCase(make);
        }

        return carRepository.findAll();
    }

    @GetMapping("/{id}")
    public Car getCarById(@PathVariable Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found in the garage with ID: " + id));
    }

    @PutMapping("/{id}")
    public Car updateCarEntirly(@PathVariable("id") Long id, @RequestBody Car updatedCar){
        return carRepository.findById(id)
                .map(existingCar -> {existingCar.setMake(updatedCar.getMake());
                    existingCar.setModel(updatedCar.getModel());
                    existingCar.setProductionYear(updatedCar.getProductionYear());

                    return carRepository.save(existingCar);
                })
                .orElseThrow(() -> new RuntimeException("Cannot rebuild: Car not found with ID: " + id));
    }

    @PatchMapping("/{id}")
    public Car updateCarPartially(@PathVariable("id") Long id, @RequestBody Car patchedCar){
        return carRepository.findById(id)
                .map( existingCar -> {
                    if(patchedCar.getMake() != null) {
                        existingCar.setMake(patchedCar.getMake());
                    }
                    if(patchedCar.getModel() != null) {
                        existingCar.setModel(patchedCar.getModel());
                    }
                    if(patchedCar.getProductionYear() != null) {
                        existingCar.setProductionYear(patchedCar.getProductionYear());
                    }
                    return carRepository.save(existingCar);
                }).orElseThrow(() -> new RuntimeException("Cannot tune up: Car not found with ID: " + id));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCar(@PathVariable Long id) {
        carRepository.deleteById(id);
    }

    @PostMapping("/{carId}/codes")
    @ResponseStatus(HttpStatus.CREATED)
    public DiagnosticCode attachDiagnosticCode(@PathVariable Long carId, @RequestBody DiagnosticCode code) {
        return garageService.addCodeToCar(carId, code);
    }

    @PostMapping("/{id}/engine")
    public Car installEngine(@PathVariable Long id, @RequestBody EngineSpec engine) {
        return garageService.swapEngine(id, engine);
    }
}
