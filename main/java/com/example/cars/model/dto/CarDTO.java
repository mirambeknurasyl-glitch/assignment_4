package com.example.cars.model.dto;

import lombok.Data;

@Data
public class CarDTO {
    private String brand;
    private String model;
    private int year;
    private double price;
}
