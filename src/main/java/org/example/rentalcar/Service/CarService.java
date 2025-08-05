package org.example.rentalcar.Service;

import org.example.rentalcar.DTO.CarFormDTO;
import org.example.rentalcar.Entity.Car;
import org.example.rentalcar.Entity.CarProducer;
import org.example.rentalcar.Repository.CarProducerRepository;
import org.example.rentalcar.Repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarService {

    @Autowired
    private CarRepository carRepository;
    @Autowired
    private CarProducerRepository carProducerRepository;

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public Optional<Car> getCarById(Long id) {
        return carRepository.findById(id);
    }

    public Car addCar(Car car) {
        if (car.getCarProducer() == null) {
            throw new IllegalArgumentException("Car producer cannot be null");
        }
        return carRepository.save(car);
    }

    public void createCarWithProducer(CarFormDTO carFormDTO) {
        Car car = new Car();
        car.setCarName(carFormDTO.getCarName());
        car.setCarModelYear(carFormDTO.getCarModelYear());
        car.setColor(carFormDTO.getColor());
        car.setCapacity(carFormDTO.getCapacity());
        car.setRentPrice(carFormDTO.getRentPrice());
        car.setStatus(carFormDTO.getStatus());
        car.setImportDate(carFormDTO.getImportDate());
        car.setDescription(carFormDTO.getDescription());

        // Nếu Admin nhập nhà sản xuất mới, tạo nhà sản xuất mới
        if (carFormDTO.getNewCarProducer() != null && !carFormDTO.getNewCarProducer().isEmpty()) {
            CarProducer newCarProducer = new CarProducer();
            newCarProducer.setProducerName(carFormDTO.getNewCarProducer());
            newCarProducer.setAddress(carFormDTO.getNewProducerAddress());
            newCarProducer.setCountry(carFormDTO.getNewProducerCountry());
            carProducerRepository.save(newCarProducer);  // Lưu nhà sản xuất mới vào cơ sở dữ liệu

            // Gán nhà sản xuất mới cho xe
            car.setCarProducer(newCarProducer);
        } else if (carFormDTO.getCarProducerId() != null) {
            // Nếu chọn nhà sản xuất từ dropdown
            CarProducer existingProducer = carProducerRepository.findById(carFormDTO.getCarProducerId())
                    .orElseThrow(() -> new IllegalArgumentException("Producer not found"));
            car.setCarProducer(existingProducer);
        }

        // Lưu xe vào cơ sở dữ liệu
        carRepository.save(car);
    }

    public Car updateCar(Long id, Car car) {
        Optional<Car> existingCarOpt = carRepository.findById(id);
        if (existingCarOpt.isPresent()) {
            Car existingCar = existingCarOpt.get();
            existingCar.setCarName(car.getCarName());
            existingCar.setCarModelYear(car.getCarModelYear());
            existingCar.setColor(car.getColor());
            existingCar.setCapacity(car.getCapacity());
            existingCar.setRentPrice(car.getRentPrice());
            existingCar.setStatus(car.getStatus());
            existingCar.setDescription(car.getDescription());
            existingCar.setImportDate(car.getImportDate());
            existingCar.setCarProducer(car.getCarProducer());  // Đảm bảo carProducer được thiết lập

            return carRepository.save(existingCar);
        } else {
            throw new IllegalArgumentException("Car not found");
        }
    }

    public void deleteCar(Long id) {
        carRepository.deleteById(id);
    }

    public List<Car> getAllAvailableCars() {
        return carRepository.findByStatus(Car.AVAILABLE);
    }

    public List<Car> getCarsByName(String name) {
        return carRepository.findByCarName(name);
    }

    public List<Car> getCarsByColor(String color) {
        return carRepository.findByColor(color);
    }
}
