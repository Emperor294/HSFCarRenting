package org.example.rentalcar.Service;

import org.example.rentalcar.Entity.Account;
import org.example.rentalcar.Entity.Customer;
import org.example.rentalcar.Repository.AccountRepository;
import org.example.rentalcar.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public String register(String accountName, String password, String customerName, String mobile, String email, String identityCard) {
        if (accountRepository.findByAccountName(accountName).isPresent()) {
            return "Account name already exists!";
        }
        if (customerRepository.findByEmail(email).isPresent()) {
            return "Email already exists!";
        }
        String encodedPassword = passwordEncoder.encode(password);

        Account account = new Account();
        account.setAccountName(accountName);
        account.setPassword(encodedPassword);
        account.setRole("USER");
        accountRepository.save(account);

        Customer customer = new Customer();
        customer.setCustomerName(customerName);
        customer.setMobile(mobile);
        customer.setEmail(email);
        customer.setAccount(account);
        customer.setIdentityCard(identityCard);
        System.out.println("IdentityCard: " + customer.getIdentityCard());
        customerRepository.save(customer);

        return null;
    }

    public Account login(String accountName, String password) {
        Optional<Account> accountOpt = accountRepository.findByAccountName(accountName);
        if (!accountOpt.isPresent()) {
            return null;
        }
        Account account = accountOpt.get();
        if (passwordEncoder.matches(password, account.getPassword())) {
            return account;
        }
        return null;
    }
}



