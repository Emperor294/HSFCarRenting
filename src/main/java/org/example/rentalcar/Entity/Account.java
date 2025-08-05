package org.example.rentalcar.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Entity
@Table(name = "Account")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AccountID")
    private Long accountID;

    @NotNull(message = "Account name cannot be null")
    @Size(min = 6, max = 20, message = "Account name must be between 6 and 20 characters")
    @Column(name = "AccountName", nullable = false, unique = true)
    private String accountName;

    @NotNull(message = "Password cannot be null")
    @Size(min = 6, max = 20, message = "Password must be between 6 and 20 characters")
    @Column(name = "Password", nullable = false)
    private String password;

    @NotNull
    @Column(name = "Role", nullable = false)
    private String role;
}
