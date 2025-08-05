package org.example.rentalcar.Controller;
import org.example.rentalcar.Entity.*;
import org.example.rentalcar.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
@Controller
@RequestMapping("/customer")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @Autowired
    private CarRentalService carRentalService;

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private CarService carService;

    @GetMapping("/customerDashboard")
    public String customerDashboard(Authentication authentication, Model model) {
        String username = authentication.getName();
        model.addAttribute("username", username);
        Customer customer = customerService.findByAccountName(username).orElse(null);
        if (customer != null) {
            model.addAttribute("customer", customer);
        }
        return "customer/customerDashboard";
    }

    @GetMapping("/updateProfile")
    public String showUpdateProfileForm(Authentication authentication, Model model) {
        String accountName = authentication.getName();
        Customer customer = customerService.findByAccountName(accountName).orElse(null);
        if (customer == null) {
            return "redirect:/customer/customerDashboard";
        }
        model.addAttribute("customer", customer);
        return "customer/updateProfile";
    }

    @PostMapping("/updateProfile")
    public String updateProfile(@ModelAttribute Customer customer,
                                Account account,
                                Model model,
                                Authentication authentication) {

        String accountName = authentication.getName();
        Customer existingCustomer = customerService.findByAccountName(accountName).orElse(null);

        if (existingCustomer == null) {
            return "redirect:/customer/customerDashboard"; // Nếu không tìm thấy, chuyển về dashboard
        }

        if (!existingCustomer.getEmail().equals(customer.getEmail()) &&
                customerService.findByEmail(customer.getEmail()).isPresent()) {
            model.addAttribute("error", "Email is exist!");
            return "customer/updateProfile"; // Nếu có lỗi, quay lại trang cập nhật
        }

        if (!existingCustomer.getIdentityCard().equals(customer.getIdentityCard()) &&
                customerService.findByIdentityCard(customer.getIdentityCard()).isPresent()) {
            model.addAttribute("error", "Identity is exist!");
            return "customer/updateProfile"; // Nếu có lỗi, quay lại trang cập nhật
        }

        if (!existingCustomer.getLicenceNumber().equals(customer.getLicenceNumber()) &&
                customerService.findByLicenceNumber(customer.getLicenceNumber()).isPresent()) {
            model.addAttribute("error", "Licence Number is exist!");
            return "customer/updateProfile";
        }

        existingCustomer.setCustomerName(customer.getCustomerName());
        existingCustomer.setMobile(customer.getMobile());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setIdentityCard(customer.getIdentityCard());
        existingCustomer.setBirthday(customer.getBirthday());
        existingCustomer.setLicenceNumber(customer.getLicenceNumber());
        existingCustomer.setLicenceDate(customer.getLicenceDate());

        customerService.addCustomer(existingCustomer);
        return "redirect:/customer/customerDashboard";
    }


    @GetMapping("/rentalsHistory")
    public String viewRentals(Authentication authentication, Model model) {
        String accountName = authentication.getName();
        Customer customer = customerService.findByAccountName(accountName).orElse(null);
        if (customer == null) {
            return "redirect:/customer/customerDashboard";
        }
        List<CarRental> rental = carRentalService.getRentalsByCustomer(customer);
        model.addAttribute("rental", rental);
        return "customer/viewRentals";
    }

    @GetMapping("/createRental")
    public String showCreateRentalForm(Model model) {
        CarRental rental = new CarRental();
        model.addAttribute("rental", rental);
        model.addAttribute("cars", carService.getAllAvailableCars());
        return "customer/createRental";
    }

    @PostMapping("/createRental")
    public String createRental(@ModelAttribute CarRental rental,
                               @RequestParam("selectedCars") List<Long> selectedCars,
                               Authentication authentication) {
        String accountName = authentication.getName();
        Customer customer = customerService.findByAccountName(accountName).orElse(null);
        if (customer == null) {
            return "redirect:/customer/customerDashboard";
        }
        for (Long carId : selectedCars) {
            Car car = carService.getCarById(carId).orElse(null);
            if (car != null) {
                if (car.getStatus().equals(Car.MAINTENANCE)) {
                    return "redirect:/customer/customerDashboard?error=CarInMaintenance";
                } else if (car.getStatus().equals(Car.RENTED)) {
                    return "redirect:/customer/customerDashboard?error=CarAlreadyRented";
                }
                rental.setCar(car);
                rental.setCustomer(customer);
                rental.setStatus(CarRental.PENDING);
                rental.setRentPrice(car.getRentPrice());
                car.setStatus(Car.RENTED);
                carRentalService.saveCarRental(rental);
                carService.addCar(car);
                return "redirect:/customer/rentalsHistory";
            }
        }
        return "redirect:/customer/customerDashboard";
    }

    @PostMapping("/cancelRental")
    public String cancelRental(@RequestParam Long rentalId) {
        carRentalService.cancelRental(rentalId);
        return "redirect:/customer/rentalsHistory";
    }

    @PostMapping("/completeRental")
    public String completeRental(@RequestParam Long rentalId) {
        carRentalService.completeRental(rentalId);
        return "redirect:/customer/rentalsHistory";
    }

    @GetMapping("/submitReview")
    public String showSubmitReviewForm(Authentication authentication, Model model) {
        String accountName = authentication.getName();
        Customer customer = customerService.findByAccountName(accountName).orElse(null);
        List<CarRental> rentals = carRentalService.getRentalsByCustomerId(customer.getCustomerID());
        model.addAttribute("rentals", rentals);
        model.addAttribute("review", new Review());
        return "customer/submitReview";
    }

    @PostMapping("/submitReview")
    public String submitReview(@ModelAttribute Review review, Authentication authentication) {
        String accountName = authentication.getName();
        Customer customer = customerService.findByAccountName(accountName)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        if (review.getCar() == null) {
            return "redirect:/customer/submitReview?error=PleaseSelectCarToReview";
        }

        review.setCustomer(customer);
        reviewService.saveReview(review);
        return "redirect:/customer/customerDashboard";
    }



}
