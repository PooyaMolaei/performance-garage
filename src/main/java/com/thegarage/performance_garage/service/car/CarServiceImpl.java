package com.thegarage.performance_garage.service.car;

import com.thegarage.performance_garage.dto.car.CarRequestDTO;
import com.thegarage.performance_garage.dto.car.CarResponseDTO;
import com.thegarage.performance_garage.model.car.Car;
import com.thegarage.performance_garage.repository.car.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;

    @Override
    public CarResponseDTO createCar(CarRequestDTO requestDTO) {
        Car car = new Car();
        car.setMake(requestDTO.getMake());
        car.setModel(requestDTO.getModel());
        car.setProductionYear(requestDTO.getProductionYear());

        Car savedCar = carRepository.save(car);

        return mapToResponseDTO(savedCar);
    }

    @Override
    public Page<CarResponseDTO> getCars(String make, Pageable pageable) {
        Page<Car> carPage;

        if (make != null && !make.trim().isEmpty()) {
            carPage = carRepository.findByMakeIgnoreCase(make, pageable);
        } else {
            carPage = carRepository.findAll(pageable);
        }

        return carPage.map(this::mapToResponseDTO);
    }

    @Override
    public CarResponseDTO updateCar(Long id, CarRequestDTO requestDTO) {
        Car existingCar = carRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Car not found with ID: " + id));

        existingCar.setMake(requestDTO.getMake());
        existingCar.setModel(requestDTO.getModel());
        existingCar.setProductionYear(requestDTO.getProductionYear());

        Car updatedCar = carRepository.save(existingCar);
        return mapToResponseDTO(updatedCar);
    }

    @Override
    public void deleteCar(Long id) {
        carRepository.deleteById(id);
    }

    private CarResponseDTO mapToResponseDTO(Car car) {
        CarResponseDTO dto = new CarResponseDTO();
        dto.setId(car.getId());
        dto.setMake(car.getMake());
        dto.setModel(car.getModel());
        dto.setProductionYear(car.getProductionYear());
        return dto;
    }
}