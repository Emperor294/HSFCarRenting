package org.example.rentalcar.Controller;

import org.example.rentalcar.DTO.RegisterFormDTO;
import org.example.rentalcar.Entity.Account;
import org.example.rentalcar.Entity.Customer;
import org.example.rentalcar.Service.AccountService;
import org.example.rentalcar.Service.AuthService;
import org.example.rentalcar.Service.CarRentalService;
import org.example.rentalcar.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import javax.validation.Valid;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("registerForm", new RegisterFormDTO());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("registerForm") @Valid RegisterFormDTO registerForm,
                           BindingResult result, RedirectAttributes redirectAttributes, Model model) {

        Account account = registerForm.getAccount();
        Customer customer = registerForm.getCustomer();

        if (result.hasErrors()) {
            return "register";
        }
        if (accountService.findByAccountName(account.getAccountName()).isPresent()) {
            model.addAttribute("error", "Account Name is exist!");
            return "register";
        }
        if (customerService.findByEmail(customer.getEmail()).isPresent()) {
            model.addAttribute("error", "Email is exist!");
            return "register";
        }
        if (customerService.findByIdentityCard(customer.getIdentityCard()).isPresent()) {
            model.addAttribute("error", "Identity Card is exist!");
            return "register";
        }

        String encodedPassword = passwordEncoder.encode(account.getPassword());
        account.setPassword(encodedPassword);
        account.setRole("USER");
        accountService.addAccount(account);
        customer.setAccount(account);
        customerService.addCustomer(customer);
        return "redirect:/auth/login";
    }

}

