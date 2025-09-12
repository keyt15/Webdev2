package com.crud.webdev2.Repository;

import com.crud.webdev2.Model.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByMakeContainingIgnoreCaseOrModelContainingIgnoreCaseOrLicensePlateContainingIgnoreCase(
            String make, String model, String licensePlate
    );
}