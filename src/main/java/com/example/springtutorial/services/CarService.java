package com.example.springtutorial.services;
import com.example.springtutorial.model.Car;
import com.example.springtutorial.repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CarService {

    @Autowired
    private CarRepository carRepository;

    public List<Car> findAll(){
        return carRepository.findAll();
    }

    public Car save(Car car){
        car.setModel(car.getModel().toUpperCase());
        return carRepository.save(car);
    }

    public void delete(String id){
        if(carRepository.findById(id).isPresent()){
            carRepository.deleteById(id);
        }else{
            throw new RuntimeException("Car not found");
        }
    }
}
