package org.example.rentalcar.DTO;

import lombok.Data;
import org.example.rentalcar.Entity.Account;
import org.example.rentalcar.Entity.Customer;

import javax.validation.Valid;

@Data
public class RegisterFormDTO {

    @Valid
    private Account account = new Account();
    @Valid
    private Customer customer = new Customer();

}
