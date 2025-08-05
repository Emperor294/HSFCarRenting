package org.example.rentalcar.Repository;

import org.example.rentalcar.Entity.Account;
import org.example.rentalcar.Entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByEmail(String email);
    Optional<Customer> findByAccount_AccountName(String accountName);
    Optional<Customer> findByLicenceNumber(String licenceNumber);
    Optional<Customer> findByIdentityCard(String identityCard);

}
