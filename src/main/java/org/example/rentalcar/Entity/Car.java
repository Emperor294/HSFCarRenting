package org.example.rentalcar.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


import org.springframework.format.annotation.DateTimeFormat;


import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.util.Date;

@Entity
@Table(name = "Car")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CarID")
    private Long carID;

    @Column(name = "CarName", nullable = false)
    private String carName;

    @Column(name = "CarModelYear")
    private Integer carModelYear;

    @Column(name = "Color")
    private String color;

    @Column(name = "Capacity")
    private Integer capacity;

    @Column(name = "Description")
    private String description;

    @Column(name = "ImportDate")
    private Date importDate;

    @Column(name = "RentPrice", nullable = false)
    private Double rentPrice;

    @Column(name = "Status")
    private String status;

    @ManyToOne
    @JoinColumn(name = "ProducerID", nullable = false)
    private CarProducer carProducer;

    public static final String AVAILABLE = "AVAILABLE";
    public static final String RENTED = "RENTED";
    public static final String MAINTENANCE = "MAINTENANCE";

}
