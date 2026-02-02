package com.example.demo.Entity.Relationship_Tables;

import java.time.LocalDate;

import com.example.demo.Entity.Blood_Bank;
import com.example.demo.Entity.Donor;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Donation {
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Id
    private Integer donation_id;

    @ManyToOne
    @JoinColumn(name = "donor_id", nullable = false)
    private Donor donor;

    @ManyToOne
    @JoinColumn(name = "bank_id", nullable = false)
    private Blood_Bank bank;

    private LocalDate donation_date;
}

// CREATE TABLE donation (
//     donation_id INT PRIMARY KEY AUTO_INCREMENT,
//     donor_id INT,
//     bank_id INT,
//     donation_date DATE,
//     FOREIGN KEY (donor_id) REFERENCES donor(donor_id),
//     FOREIGN KEY (bank_id) REFERENCES blood_bank(bank_id)
// );
