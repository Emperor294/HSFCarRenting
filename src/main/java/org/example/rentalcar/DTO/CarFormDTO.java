package org.example.rentalcar.DTO;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.util.Date;

@Data
public class CarFormDTO {

    @NotNull(message = "Car name cannot be null")
    private String carName;


    private String description;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date importDate;

    @Min(value = 1900, message = "Car model year must be greater than or equal to 1900")
    @Max(value = 2025, message = "Car model year cannot be after the current year")
    private Integer carModelYear;

    private String color;

    private Integer capacity;

    private Double rentPrice;

    @NotNull(message = "Car status cannot be null")
    @Pattern(regexp = "AVAILABLE|RENTED|MAINTENANCE", message = "Status must be one of: AVAILABLE, RENTED, MAINTENANCE")
    private String status;

    private Long carProducerId;

    private String newCarProducer;
    private String newProducerAddress;
    private String newProducerCountry;

}

