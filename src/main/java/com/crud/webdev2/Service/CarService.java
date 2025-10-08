package com.crud.webdev2.Service;


import com.crud.webdev2.DTO.CarDTO;
import com.crud.webdev2.Model.Car;
import com.crud.webdev2.Repository.CarRepository;
import com.crud.webdev2.exception.CarNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {
    private final CarRepository repository;

    public CarService(CarRepository repository){
        this.repository = repository;
    }

    public List<Car> findAll(){
        return repository.findAll();
    }

    public Car findById(long id){
        return repository.findById(id).orElse(null);
    }

    public Car save(CarDTO car){
        Car newCar = new Car();
        newCar.setModel(car.getModel());
        newCar.setYear(car.getYear());
        newCar.setColor(car.getColor());
        newCar.setMake(car.getMake());
        newCar.setBodyType(car.getBodyType());
        newCar.setEngineType(car.getEngineType());
        newCar.setLicensePlate( car.getLicensePlate());
        newCar.setTransmission(car.getTransmission());
        return repository.save(newCar);
    }

    public Car updateCar(long id, CarDTO carDTO){
        Car car = repository.findById(id).orElseThrow(()-> new CarNotFoundException("Car", id));
        car.setModel(carDTO.getModel());
        car.setYear(carDTO.getYear());
        car.setColor(carDTO.getColor());
        car.setMake(carDTO.getMake());
        car.setBodyType(carDTO.getBodyType());
        car.setEngineType(carDTO.getEngineType());
        car.setLicensePlate(carDTO.getLicensePlate());
        car.setTransmission(carDTO.getTransmission());
        return repository.save(car);
    }

    public void deleteCar(long id){
        repository.deleteById(id);
    }
}