package org.example.rentalcar.Controller;

import org.example.rentalcar.DTO.CarFormDTO;
import org.example.rentalcar.Entity.*;
import org.example.rentalcar.Repository.CarRentalRepository;
import org.example.rentalcar.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private CarService carService;

    @Autowired
    private CarProducerService carProducerService;

    @Autowired
    private CarRentalService carRentalService;

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private CarRentalRepository carRentalRepository;

    // Admin Dashboard chính
    @GetMapping("/adminDashboard")
    public String adminDashboard(Authentication authentication, Model model) {
        // Lấy thông tin tài khoản của người dùng đang đăng nhập
        String username = authentication.getName();

        // Lấy thông tin Customer tương ứng với tài khoản
        Optional<Customer> customerOpt = customerService.findByAccountName(username);
        if (customerOpt.isPresent()) {
            model.addAttribute("customer", customerOpt.get());  // Truyền customer vào model
        }

        model.addAttribute("username", username);
        model.addAttribute("role", "ADMIN");

        return "admin/adminDashboard";  // Trả về trang dashboard
    }


    // Quản lý customer
    @GetMapping("/manageCustomers")
    public String manageCustomers(Model model) {
        List<Customer> customers = customerService.getAllCustomers();
        model.addAttribute("customers", customers);
        return "admin/manageCustomers";  // view: admin/manageCustomers.html
    }

    // Xem chi tiết customer
    @GetMapping("/manageCustomers/{id}")
    public String viewCustomer(@PathVariable Long id, Model model) {
        Optional<Customer> customer = customerService.getCustomerById(id);
        if (customer.isPresent()) {
            model.addAttribute("customer", customer.get());
            return "admin/customerDetail"; // view: admin/customerDetail.html
        } else {
            return "redirect:/admin/manageCustomers";
        }
    }

    // Chỉnh sửa customer
    @GetMapping("/manageCustomers/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Customer> customer = customerService.getCustomerById(id);
        if (customer.isPresent()) {
            model.addAttribute("customer", customer.get());
            return "admin/editCustomer";  // Trang chỉnh sửa thông tin khách hàng
        }
        return "redirect:/admin/manageCustomers";
    }

    @PostMapping("/manageCustomers/edit/{id}")
    public String updateCustomer(@PathVariable Long id, @ModelAttribute Customer customer, Model model) {
        Optional<Account> existingAccountOpt = accountService.findByAccountName(customer.getAccount().getAccountName());
        if (existingAccountOpt.isPresent()) {
            Account existingAccount = existingAccountOpt.get();
            customer.setAccount(existingAccount);
        } else {
            Account account = customer.getAccount();
            accountService.addAccount(account);
            customer.setAccount(account);
        }

        customer.setCustomerID(id);
        customerService.addCustomer(customer);
        return "redirect:/admin/manageCustomers";
    }

    // Xóa customer
    @GetMapping("/manageCustomers/delete/{id}")
    public String deleteCustomer(@PathVariable Long id, RedirectAttributes redirectAttributes) {

        // Kiểm tra xem khách hàng có đang có giao dịch cho thuê xe không (với trạng thái "ON_GOING")
        List<CarRental> rentals = carRentalService.getRentalsByCustomerId(id);

        // Kiểm tra nếu có giao dịch thuê xe có trạng thái "ON_GOING"
        for (CarRental rental : rentals) {
            if (rental.getStatus().equals(CarRental.ON_GOING)) {
                // Nếu khách hàng đang có giao dịch thuê xe đang hoạt động, không xóa được
                redirectAttributes.addFlashAttribute("error", "Customer has ongoing rentals and cannot be deleted.");
                return "redirect:/admin/manageCustomers";  // Quay lại trang quản lý khách hàng
            }
        }

        // Nếu không có giao dịch thuê xe hoặc không có giao dịch nào đang hoạt động, tiến hành xóa khách hàng
        customerService.deleteCustomer(id);  // Xóa khách hàng
        accountService.deleteAccount(id);  // Xóa tài khoản của khách hàng

        return "redirect:/admin/manageCustomers";  // Quay lại danh sách khách hàng
    }



    // ////////////////////////////////////////////////////////////////////////////////////////////
    // Quản lý xe
    @GetMapping("/manageCars")
    public String manageCars(Model model) {
        List<Car> cars = carService.getAllCars();
        model.addAttribute("cars", cars);
        return "admin/manageCars";
    }

    // Tạo xe mới
    @GetMapping("/manageCars/create")
    public String showCreateCarForm(Model model) {
        model.addAttribute("carForm", new CarFormDTO());  // Khởi tạo DTO cho form
        List<CarProducer> carProducers = carProducerService.getAllCarProducers();
        model.addAttribute("carProducers", carProducers);  // Truyền các nhà sản xuất có sẵn vào form
        return "admin/createCar";
    }

    @PostMapping("/manageCars/create")
    public String createCar(@ModelAttribute CarFormDTO carFormDTO) {
        // Gọi service để xử lý việc tạo xe mới và lưu nhà sản xuất nếu cần
        carService.createCarWithProducer(carFormDTO);
        return "redirect:/admin/manageCars";  // Quay lại danh sách xe sau khi tạo
    }

    // Chỉnh sửa xe
    @GetMapping("/manageCars/edit/{id}")
    public String showEditCarForm(@PathVariable Long id, Model model) {
        Optional<Car> car = carService.getCarById(id);
        if (car.isPresent()) {
            model.addAttribute("car", car.get());
            // Lấy tất cả các CarProducer và truyền vào model
            List<CarProducer> carProducers = carProducerService.getAllCarProducers();
            model.addAttribute("carProducers", carProducers);  // Truyền vào model
            return "admin/editCar";
        }
        return "redirect:/admin/manageCars";  // Nếu không tìm thấy xe, quay lại danh sách
    }

    @PostMapping("/manageCars/edit/{id}")
    public String updateCar(@PathVariable Long id, @ModelAttribute Car car) {
        car.setCarID(id);  // Đảm bảo ID không thay đổi khi cập nhật
        carService.updateCar(id, car);  // Gọi service để cập nhật xe
        return "redirect:/admin/manageCars";  // Sau khi cập nhật, quay lại danh sách xe
    }

    // Xóa xe
    @GetMapping("/manageCars/delete/{id}")
    public String deleteCar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        // Lấy thông tin xe theo ID
        Car car = carService.getCarById(id).orElse(null);

        if (car != null && car.getStatus().equals(Car.RENTED)) {
            // Nếu trạng thái là 'RENTED', không cho phép xóa xe
            redirectAttributes.addFlashAttribute("error", "You cannot delete a car that is currently rented.");
            return "redirect:/admin/manageCars";  // Quay lại danh sách xe
        }

        // Nếu trạng thái không phải 'RENTED', cho phép xóa xe
        carService.deleteCar(id);  // Xóa xe khỏi cơ sở dữ liệu

        return "redirect:/admin/manageCars";  // Quay lại danh sách xe
    }


    // ///////////////////////////////////////////////////////////////////////////////////////////

    // Quản lí thuê xe
    @GetMapping("/manageRentals")
    public String manageRentals(Model model) {
        List<CarRental> rentals = carRentalService.getAllCarRentals();
        model.addAttribute("rentals", rentals);  // Truyền danh sách giao dịch cho thuê
        return "admin/manageRentals";  // Trang hiển thị danh sách giao dịch cho thuê
    }

    // Xem chi tiết thuê xe
    @GetMapping("/manageRentals/{id}")
    public String viewRental(@PathVariable Long id, Model model) {
        Optional<CarRental> rental = carRentalService.getCarRentalById(id);
        if (rental.isPresent()) {
            model.addAttribute("rental", rental.get());  // Truyền chi tiết giao dịch cho thuê
            return "admin/rentalDetail";  // Trang hiển thị chi tiết giao dịch cho thuê
        }
        return "redirect:/admin/manageRentals";  // Nếu không tìm thấy giao dịch, quay lại danh sách
    }

    @GetMapping("/manageRentals/edit/{id}")
    public String showEditRentalForm(@PathVariable Long id, Model model) {
        Optional<CarRental> rental = carRentalService.getCarRentalById(id);
        if (rental.isPresent()) {
            model.addAttribute("rental", rental.get());
            List<Car> cars = carService.getAllCars();
            List<Customer> customers = customerService.getAllCustomers();
            model.addAttribute("cars", cars);
            model.addAttribute("customers", customers);
            return "admin/editRental";  // Trang chỉnh sửa giao dịch cho thuê
        }
        return "redirect:/admin/manageRentals";
    }

    @PostMapping("/manageRentals/edit/{id}")
    public String updateRental(@PathVariable Long id, @ModelAttribute CarRental rental) {
        carRentalService.updateCarRental(id, rental);  // Cập nhật giao dịch cho thuê
        return "redirect:/admin/manageRentals";  // Quay lại danh sách giao dịch cho thuê
    }

    // Xóa dữ lịệu thuê xe
    @GetMapping("/manageRentals/delete/{id}")
    public String deleteRental(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        // Lấy giao dịch thuê theo ID
        CarRental rental = carRentalRepository.findById(id).orElse(null);

        if (rental != null && rental.getStatus().equals(CarRental.ON_GOING)) {
            // Nếu trạng thái là 'On-Going', không cho phép xóa
            redirectAttributes.addFlashAttribute("error", "You cannot delete a rental that is currently ongoing.");
            return "redirect:/admin/manageRentals";  // Quay lại danh sách giao dịch cho thuê
        }

        // Nếu trạng thái không phải 'On-Going', cho phép xóa giao dịch thuê
        carRentalService.deleteCarRental(id);  // Xóa giao dịch cho thuê
        return "redirect:/admin/manageRentals";  // Quay lại danh sách giao dịch cho thuê
    }

    // ///////////////////////////////////////////////////////////////////////////////////////////
    // Quản lý xem đánh giá
    @GetMapping("/manageReviews")
    public String manageReviews(Model model) {
        List<Review> reviews = reviewService.getAllReviews();
        model.addAttribute("reviews", reviews);
        return "admin/manageReviews";  // Trang hiển thị danh sách đánh giá
    }

    // Xóa đánh giá
    @GetMapping("/manageReviews/delete/{id}")
    public String deleteReview(@PathVariable Long id) {
        reviewService.deleteReview(id);  // Gọi service để xóa đánh giá
        return "redirect:/admin/manageReviews";  // Quay lại trang danh sách đánh giá sau khi xóa
    }

}


