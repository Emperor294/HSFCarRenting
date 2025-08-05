package org.example.rentalcar.Service;

import org.example.rentalcar.Entity.Account;
import org.example.rentalcar.Repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(String accountName) throws UsernameNotFoundException {
        System.out.println("DEBUG: Đang vào loadUserByUsername với accountName = " + accountName);
        Optional<Account> optionalAccount = accountRepository.findByAccountName(accountName);
        if (!optionalAccount.isPresent()) {
            System.out.println("DEBUG: Không tìm thấy account với accountName = " + accountName);
            throw new UsernameNotFoundException("Account not found");
        }
        Account account = optionalAccount.get();
        // Debug thông tin lấy được
        System.out.println("DEBUG: Account loadUserByUsername: ");
        System.out.println("  accountName: " + account.getAccountName());
        System.out.println("  password: " + account.getPassword());
        System.out.println("  role: " + account.getRole());


        return User.builder()
                .username(account.getAccountName())
                .password(account.getPassword())
                .roles(account.getRole())
                .build();

    }

}
