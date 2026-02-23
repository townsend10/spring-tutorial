package com.example.springtutorial.controller;

import com.example.springtutorial.model.Car;
import com.example.springtutorial.repository.CarRepository;
import com.example.springtutorial.services.CarService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class SpringTutorialApplicationController {


    @Autowired
    private CarService carService;


    @GetMapping
    public List<Car> getAllCars(){
        return carService.findAll();
    }

    @PostMapping
    public Car createCar(@Valid @RequestBody Car car){
        return carService.save(car);
    }

    @DeleteMapping
    public String deleteCar(@PathVariable String id){
        try{
            carService.delete(id);
            return "Deleted car";
        }catch(Exception e){
            return e.getMessage();
        }
    }

}



