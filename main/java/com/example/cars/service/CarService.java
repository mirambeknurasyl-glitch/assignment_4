package com.example.cars.service;

import com.example.cars.model.entity.Car;
import java.util.List;

public interface CarService {

    Car create(Car car);
    Car getById(Long id);
    List<Car> getAll();
    Car update(Long id, Car car);
    void delete(Long id);
}
