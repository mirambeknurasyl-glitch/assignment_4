package com.example.cars.service.impl;

import com.example.cars.model.entity.Car;
import com.example.cars.repository.CarRepository;
import com.example.cars.service.CarService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;

    public CarServiceImpl(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    @Override
    public Car create(Car car) {
        return carRepository.save(car);
    }

    @Override
    public Car getById(Long id) {
        return carRepository.findById(id).orElseThrow();
    }

    @Override
    public List<Car> getAll() {
        return carRepository.findAll();
    }

    @Override
    public Car update(Long id, Car car) {
        Car existing = getById(id);
        existing.setBrand(car.getBrand());
        existing.setModel(car.getModel());
        existing.setYear(car.getYear());
        existing.setPrice(car.getPrice());
        return carRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        carRepository.deleteById(id);
    }
}
