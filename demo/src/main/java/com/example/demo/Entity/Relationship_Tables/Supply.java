package com.example.demo.Entity.Relationship_Tables;

import java.time.LocalDate;

import com.example.demo.Entity.Blood_Bank;
import com.example.demo.Entity.Hospital;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Supply {
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Id
    private Integer supply_id;

    @ManyToOne
    @JoinColumn(name = "bank_id", nullable = false)
    private Blood_Bank bank;

    @ManyToOne
    @JoinColumn(name = "hospital_id", nullable = false)
    private Hospital hospital;

    LocalDate supply_date;
}
// CREATE TABLE supply (
//     supply_id INT PRIMARY KEY AUTO_INCREMENT,
//     bank_id INT,
//     hospital_id INT,
//     supply_date DATE,
//     FOREIGN KEY (bank_id) REFERENCES blood_bank(bank_id),
//     FOREIGN KEY (hospital_id) REFERENCES hospital(hospital_id)
// );
