package org.example.rentalcar.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.example.rentalcar.Validate.Adult;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Past;
import javax.validation.constraints.Pattern;
import java.util.Date;

@Entity
@Table(name = "Customer")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CustomerID")
    private Long customerID;

    @NotNull(message = "Customer name cannot be null")
    @Column(name = "CustomerName", nullable = false)
    private String customerName;

    @Pattern(regexp = "^0[0-9]{9}$", message = "Phone number must start with 0 and contain 10 digits")
    @Column(name = "Mobile", nullable = false)
    private String mobile;

    @Past(message = "Birthday must be in the past")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Adult(message = "Customer must be at least 18 years old")
    @Column(name = "Birthday")
    private Date birthday;

    @NotNull(message = "Identity card cannot be null")
    @Column(name = "IdentityCard", nullable = false)
    private String identityCard;

    @Column(name = "LicenceNumber")
    private String licenceNumber;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "LicenceDate")
    private Date licenceDate;

    @Column(name = "Email", nullable = false, unique = true)
    @Email(message = "Please enter a valid email address.")
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$", message = "Please enter a valid email address.")
    private String email;

    @OneToOne
    @JoinColumn(name = "AccountID", referencedColumnName = "AccountID", nullable = false)
    private Account account;
}
