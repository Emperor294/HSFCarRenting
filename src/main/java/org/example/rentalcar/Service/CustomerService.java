package org.example.rentalcar.Service;

import org.example.rentalcar.Entity.CarRental;
import org.example.rentalcar.Entity.Customer;
import org.example.rentalcar.Repository.CarRentalRepository;
import org.example.rentalcar.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    public Customer addCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public Optional<Customer> findByAccountName(String accountName) {
        return customerRepository.findByAccount_AccountName(accountName);
    }

    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

    public Optional<Customer> findByEmail(String email) {
        return customerRepository.findByEmail(email);
    }

    public Optional<Customer> findByLicenceNumber(String licenceNumber) {
        return customerRepository.findByLicenceNumber(licenceNumber);
    }

    public Optional<Customer> findByIdentityCard(String identityCard) {
        return customerRepository.findByIdentityCard(identityCard);
    }
}