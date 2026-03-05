package com.thegarage.performance_garage.controller;

import com.thegarage.performance_garage.dto.car.CarRequestDTO;
import com.thegarage.performance_garage.dto.car.CarResponseDTO;
import com.thegarage.performance_garage.service.car.CarService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;

    @PostMapping
    public ResponseEntity<CarResponseDTO> createCar(@Valid @RequestBody CarRequestDTO requestDTO) {
        CarResponseDTO response = carService.createCar(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<CarResponseDTO>> getCars(
            @RequestParam(required = false) String make,
            Pageable pageable) {

        Page<CarResponseDTO> response = carService.getCars(make, pageable);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarResponseDTO> updateCar(
            @PathVariable Long id,
            @Valid @RequestBody CarRequestDTO requestDTO) {

        CarResponseDTO response = carService.updateCar(id, requestDTO);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCar(@PathVariable Long id) {
        carService.deleteCar(id);
        return ResponseEntity.noContent().build();
    }
}