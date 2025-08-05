package org.example.rentalcar.Service;

import org.example.rentalcar.Entity.Account;
import org.example.rentalcar.Repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    public boolean isAccountNameExists(String accountName) {
        return accountRepository.findByAccountName(accountName).isPresent();
    }

    public Account addAccount(Account account) {
        return accountRepository.save(account);
    }

    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }

    public Optional<Account> findByAccountName(String accountName) {
        return accountRepository.findByAccountName(accountName);
    }

}
