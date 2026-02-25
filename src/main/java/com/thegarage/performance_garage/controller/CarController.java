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
    private final CarRepository carRepository;  // it's bad idea to adding repository inside of controllers
    private final GarageService garageService;

    //handle it with Lombok annotations
    public CarController(CarRepository carRepository, GarageService garageService) {
        this.carRepository = carRepository;
        this.garageService = garageService;
    }

    //we have to add swagger to project take R&D about this lib
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Car addCar(@RequestBody Car newCar) { // red flag rever ever use your datamodel(db model) outside of services, in controller just dto
        return carRepository.save(newCar); // use services instead of repository in your
    }


    @GetMapping
    /*
    return must be Pageable
    Pageable of DTOs
    you must put `make` into query no in business logic
    put business into service not in controller body
     */
    public Iterable<Car> getCars(@RequestParam(required = false) String make) {
        if (make != null) {
            return carRepository.findByMakeIgnoreCase(make);
        }

        return carRepository.findAll();
    }

    @GetMapping("/{id}")
    //response DTOs
    public Car getCarById(@PathVariable Long id) {
        return carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found in the garage with ID: " + id));
    }

    @PutMapping("/{id}")
    /*
    use DTOs in both input and outputs
    take some validation on input body (take R&D an find correct annotations for this matter)
    put business code flow inside services
     */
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
    /*
    it's better to be  PUT Method
    use DTOs
    take validation
    and put in services
     */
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
        /*
        put in service
        R&D about soft delete
         */
        carRepository.deleteById(id);
    }

    /*
        it's better to not using path variable in post method put every thing into request body for saving something in db
     use DTOs
     */
    @PostMapping("/{carId}/codes")
    @ResponseStatus(HttpStatus.CREATED)
    public DiagnosticCode attachDiagnosticCode(@PathVariable Long carId, @RequestBody DiagnosticCode code) {
        return garageService.addCodeToCar(carId, code);//it's great
    }

    /*
    it's better to not using path variable in post method put every thing into request body for saving something in db
 use DTOs
 */
    @PostMapping("/{id}/engine")
    public Car installEngine(@PathVariable Long id, @RequestBody EngineSpec engine) {
        return garageService.swapEngine(id, engine);
    }
}
