package com.thegarage.performance_garage.service.car;

import com.thegarage.performance_garage.dto.car.CarRequestDTO;
import com.thegarage.performance_garage.dto.car.CarResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface CarService {
    CarResponseDTO createCar(CarRequestDTO requestDTO);
    Page<CarResponseDTO> getCars(String make, Pageable pageable);
    CarResponseDTO updateCar(Long id, CarRequestDTO requestDTO);
    void deleteCar(Long id);
}
