package org.example.rentalcar.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Size;

@Entity
@Table(name = "Review")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ReviewID")
    private Long reviewID;

    @Column(name = "ReviewStar", nullable = false)
    @Min(value = 1, message = "Review star must be between 1 and 5")
    @Max(value = 5, message = "Review star must be between 1 and 5")
    private Integer reviewStar;

    @Size(min = 10, max = 500, message = "Comment must be between 10 and 500 characters")
    @Column(name = "Comment")
    private String comment;

    @ManyToOne
    @JoinColumn(name = "CustomerID", nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "CarID", nullable = false)
    private Car car;


}