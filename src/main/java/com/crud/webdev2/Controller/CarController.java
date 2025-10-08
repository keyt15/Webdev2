package com.crud.webdev2.Controller;

import com.crud.webdev2.DTO.CarDTO;
import com.crud.webdev2.Model.Car;
import com.crud.webdev2.Repository.CarRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CarController {

    private final CarRepository carRepository;

    public CarController(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    // Changed from "/" to "/cars"
    @GetMapping("/cars")
    public String index(Model model) {
        List<Car> cars = carRepository.findAll();
        model.addAttribute("cars", cars);
        return "car"; // your list view (car.html)
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("car", new CarDTO());
        return "add"; // your form view (add.html)
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("car") @Valid CarDTO car, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("car", car);
            return "add";
        }

        Car newCar = new Car();
        newCar.setMake(car.getMake());
        newCar.setModel(car.getModel());
        newCar.setYear(car.getYear());
        newCar.setColor(car.getColor());
        newCar.setBodyType(car.getBodyType());
        newCar.setEngineType(car.getEngineType());
        newCar.setLicensePlate(car.getLicensePlate());
        newCar.setTransmission(car.getTransmission());

        carRepository.save(newCar);
        return "redirect:/cars";  // redirect to new URL
    }

    @GetMapping("/edit")
    public String edit(@RequestParam("id") Long id, Model model) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid car ID: " + id));

        CarDTO carDto = new CarDTO();
        carDto.setId(car.getId());
        carDto.setMake(car.getMake());
        carDto.setModel(car.getModel());
        carDto.setYear(car.getYear());
        carDto.setColor(car.getColor());
        carDto.setBodyType(car.getBodyType());
        carDto.setEngineType(car.getEngineType());
        carDto.setLicensePlate(car.getLicensePlate());
        carDto.setTransmission(car.getTransmission());

        model.addAttribute("car", carDto);
        return "edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute("car") @Valid CarDTO carDTO, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            // add model attributes
            return "edit";
        }

        Car existingCar = carRepository.findById(carDTO.getId()).orElse(null);
        if (existingCar == null) {
            return "redirect:/cars";
        }

        // update fields
        existingCar.setMake(carDTO.getMake());
        existingCar.setModel(carDTO.getModel());
        existingCar.setYear(carDTO.getYear());
        existingCar.setLicensePlate(carDTO.getLicensePlate());
        existingCar.setColor(carDTO.getColor());
        existingCar.setBodyType(carDTO.getBodyType());
        existingCar.setEngineType(carDTO.getEngineType());
        existingCar.setTransmission(carDTO.getTransmission());

        carRepository.save(existingCar);

        return "redirect:/cars";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("id") Long id) {
        carRepository.deleteById(id);
        return "redirect:/cars";  // redirect to new URL
    }
}