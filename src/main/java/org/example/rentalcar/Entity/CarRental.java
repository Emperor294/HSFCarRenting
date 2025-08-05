package org.example.rentalcar.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.FutureOrPresent;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.util.Date;

@Entity
@Table(name = "CarRental")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarRental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "RentalID")
    private Long rentalID;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "PickupDate", nullable = false)
    @FutureOrPresent(message = "Pickup date must be today or in the future")
    private Date pickupDate;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "ReturnDate", nullable = false)
    private Date returnDate;

    @Column(name = "RentPrice", nullable = false)
    private Double rentPrice;

    @Column(name = "Status", nullable = false)
    @NotNull(message = "Rental status cannot be null")
    @Pattern(regexp = "PENDING|ON_GOING|COMPLETED|CANCELLED", message = "Invalid rental status")
    private String status;

    @ManyToOne
    @JoinColumn(name = "CustomerID", nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "CarID", nullable = false)
    private Car car;

    public static final String PENDING = "PENDING";
    public static final String ON_GOING = "ON_GOING";
    public static final String COMPLETED = "COMPLETED";
    public static final String CANCELLED = "CANCELLED";

}