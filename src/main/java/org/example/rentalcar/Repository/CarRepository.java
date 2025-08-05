package org.example.rentalcar.Repository;


import org.example.rentalcar.Entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByCarName(String carName);
    List<Car> findByColor(String color);
    List<Car> findByStatus(String status);
    List<Car> findByCarProducerProducerID(Long producerID);

}
