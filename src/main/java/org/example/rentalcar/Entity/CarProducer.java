package org.example.rentalcar.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "CarProducer")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarProducer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProducerID")
    private Long producerID;

    @Column(name = "ProducerName", nullable = false)
    private String producerName;

    @Column(name = "Address")
    private String address;

    @Column(name = "Country")
    private String country;
}
