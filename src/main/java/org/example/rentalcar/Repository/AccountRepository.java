package org.example.rentalcar.Repository;

import org.example.rentalcar.Entity.Account;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;
import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByAccountName(String accountName);

    boolean existsByAccountName(String accountName);

    List<Account> findByAccountNameContainingIgnoreCase(String name);

}
