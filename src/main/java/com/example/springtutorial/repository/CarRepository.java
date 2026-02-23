package com.example.springtutorial.repository;

import com.example.springtutorial.model.Car;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends MongoRepository<Car, String> {
    List<Car> findByColor(String color);
    List<Car> findByModel(String model);

}
