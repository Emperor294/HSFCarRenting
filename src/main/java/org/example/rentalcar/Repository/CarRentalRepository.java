package org.example.rentalcar.Repository;

import org.example.rentalcar.Entity.CarRental;
import org.example.rentalcar.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface CarRentalRepository extends JpaRepository<CarRental, Long> {
    List<CarRental> findByCustomerCustomerID(Long customerID);
    List<CarRental> findByPickupDateBetween(LocalDate startDate, LocalDate endDate);
    List<CarRental> findByCustomer(Customer customer);
}
