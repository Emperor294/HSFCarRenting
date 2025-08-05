package org.example.rentalcar.Service;

import org.example.rentalcar.Entity.Car;
import org.example.rentalcar.Entity.CarRental;
import org.example.rentalcar.Entity.Customer;
import org.example.rentalcar.Repository.CarRentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarRentalService {

    @Autowired
    private CarRentalRepository carRentalRepository;

    @Autowired
    private CarService carService;

    public List<CarRental> getAllCarRentals() {
        return carRentalRepository.findAll();
    }

    public Optional<CarRental> getCarRentalById(Long id) {
        return carRentalRepository.findById(id);
    }

    public CarRental saveCarRental(CarRental carRental) {
        return carRentalRepository.save(carRental);
    }

    public void updateCarRental(Long id, CarRental rental) {
        Optional<CarRental> existingRental = carRentalRepository.findById(id);
        if (existingRental.isPresent()) {
            CarRental updatedRental = existingRental.get();
            updatedRental.setPickupDate(rental.getPickupDate());
            updatedRental.setReturnDate(rental.getReturnDate());
            updatedRental.setRentPrice(rental.getRentPrice());
            updatedRental.setStatus(rental.getStatus());
            updatedRental.setCar(rental.getCar());
            updatedRental.setCustomer(rental.getCustomer());
            carRentalRepository.save(updatedRental);  // Cập nhật giao dịch cho thuê
        } else {
            throw new IllegalArgumentException("Rental not found");
        }
    }

    public void deleteCarRental(Long id) {
        carRentalRepository.deleteById(id);
    }

    public List<CarRental> getRentalsByCustomer(Customer customer) {
        return carRentalRepository.findByCustomer(customer);
    }

    public List<CarRental> getRentalsByCustomerId(Long customerID) {
        return carRentalRepository.findByCustomerCustomerID(customerID);
    }

    public void completeRental(Long rentalId) {
        // Lấy giao dịch thuê theo ID
        CarRental rental = carRentalRepository.findById(rentalId).orElse(null);

        if (rental != null && rental.getStatus().equals(CarRental.ON_GOING)) {
            rental.setStatus(CarRental.COMPLETED);  // Đặt trạng thái giao dịch thuê là 'Completed'
            rental.getCar().setStatus(Car.AVAILABLE);  // Đặt trạng thái xe thành 'RENTED'

            // Lưu lại giao dịch thuê và cập nhật trạng thái xe
            carRentalRepository.save(rental);
            carService.addCar(rental.getCar());  // Cập nhật trạng thái xe
        }
    }

    public void cancelRental(Long rentalId) {
        // Lấy giao dịch thuê theo ID
        CarRental rental = carRentalRepository.findById(rentalId).orElse(null);

        if (rental != null && rental.getStatus().equals(CarRental.ON_GOING)) {
            // Đặt trạng thái của giao dịch thuê là 'Cancelled'
            rental.setStatus(CarRental.CANCELLED);
            // Đặt trạng thái xe lại là 'AVAILABLE'
            rental.getCar().setStatus(Car.AVAILABLE);

            // Lưu lại giao dịch thuê và cập nhật trạng thái xe
            carRentalRepository.save(rental);
            carService.addCar(rental.getCar());  // Cập nhật trạng thái xe
        }
    }
}
