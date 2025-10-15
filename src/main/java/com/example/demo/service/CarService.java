package com.example.demo.service;

import com.example.demo.dto.CarDto;
import com.example.demo.entity.Car;
import com.example.demo.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CarService {

    private final CarRepository carRepository;

    @Transactional
    public CarDto getById(Long carId) {
        Car car = carRepository.getReferenceById(carId);
        return toCarDto(car);
    }

    @Transactional
    public List<CarDto> findAll() {
        return carRepository.findAll().stream()
            .map(this::toCarDto)
            .toList();
    }

    @Transactional
    public void deleteById(Long carId) {
        carRepository.deleteById(carId);
    }

    @Transactional
    public CarDto saveNew(CarDto carDto) {
        Car newCar = Car.builder()
            .name(carDto.getName())
            .description(carDto.getDescription())
            .build();

        return toCarDto(carRepository.save(newCar));
    }

    @Transactional
    public CarDto edit(Long carId, CarDto carDto) {
        var car = carRepository.getReferenceById(carId);
        car.setName(carDto.getName());
        car.setDescription(carDto.getDescription());

        return toCarDto(carRepository.save(car));
    }

    @Transactional
    public List<CarDto> findAllWithFilers(String name) {
        return carRepository.findAllByName(name).stream()
            .map(this::toCarDto)
            .toList();
    }

    private CarDto toCarDto(Car car) {
        return CarDto.builder()
            .id(car.getId())
            .name(car.getName())
            .description(car.getDescription())
            .build();
    }

}
