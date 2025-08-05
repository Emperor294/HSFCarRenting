package org.example.rentalcar.Service;

import org.example.rentalcar.Entity.CarProducer;
import org.example.rentalcar.Repository.CarProducerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarProducerService {

    @Autowired
    private CarProducerRepository carProducerRepository;

    public List<CarProducer> getAllCarProducers() {
        return carProducerRepository.findAll();
    }

    public Optional<CarProducer> getCarProducerById(Long id) {
        return carProducerRepository.findById(id);
    }

    public CarProducer saveCarProducer(CarProducer carProducer) {
        return carProducerRepository.save(carProducer);
    }

    public void deleteCarProducer(Long id) {
        carProducerRepository.deleteById(id);
    }
}
