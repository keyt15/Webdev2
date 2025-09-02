package com.crud.webdev2.Controller;

import com.crud.webdev2.CarRepository;
import com.crud.webdev2.Model.Car;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CarController {

    private final CarRepository carRepository;

    public CarController(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    // ✅ List Cars
    @GetMapping("/")
    public String index(Model model) {
        List<Car> cars = carRepository.findAll();
        model.addAttribute("cars", cars);
        return "car";
    }

    // ✅ Add Car Form
    @GetMapping("/add")
    public String create(Model model) {
        model.addAttribute("car", new Car());
        return "add";
    }

    // ✅ Save New Car
    @PostMapping("/save")
    public String save(@ModelAttribute Car car) {
        carRepository.save(car);
        return "redirect:/";
    }

    // ✅ Delete Car
    @GetMapping("/delete")
    public String delete(@RequestParam("id") int id) {
        carRepository.deleteById(id);
        return "redirect:/";
    }

    // ✅ Edit Car Form
    @GetMapping("/edit")
    public String edit(@RequestParam("id") int id, Model model) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid car ID: " + id));
        model.addAttribute("car", car);
        return "edit";
    }

    // ✅ Update Car
    @PostMapping("/update")
    public String update(@ModelAttribute Car car) {
        carRepository.save(car); // save() works for both new + existing cars
        return "redirect:/";
    }
}
