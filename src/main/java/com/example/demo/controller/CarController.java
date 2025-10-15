package com.example.demo.controller;


import com.example.demo.dto.CarDto;
import com.example.demo.service.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("/api/v1/car")
@RestController
public class CarController {

    private final CarService carService;

    @GetMapping("/{carId}")
    public CarDto getById(@PathVariable("carId") Long carId) {
        return carService.getById(carId);
    }

    @GetMapping("/all")
    public List<CarDto> findAll() {
        return carService.findAll();
    }

    @GetMapping("/all/filters")
    public List<CarDto> findAllWithFilers(@RequestBody CarFilters filters) {
        return carService.findAllWithFilers(filters.name);
    }

    @DeleteMapping("/{carId}")
    public void deleteById(@PathVariable("carId") Long carId) {
        carService.deleteById(carId);
    }

    @PostMapping
    public CarDto saveNew(@RequestBody CarDto carDto) {
        return carService.saveNew(carDto);
    }

    @PutMapping("/edit/{carId}")
    public CarDto edit(@PathVariable(value = "carId") Long carId, @RequestBody CarDto carDto) {
        return carService.edit(carId, carDto);
    }

    private record CarFilters(String name) {}
}
