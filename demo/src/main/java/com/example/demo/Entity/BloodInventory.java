package com.example.demo.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;


@Entity
@Data
public class BloodInventory {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer inventoryId;
    @ManyToOne
    @JoinColumn(name = "bank_id",nullable=false)
    private Blood_Bank bank;

    private String bloodGroup;
    private Integer unitsAvailable;
    private LocalDate expiryDate;
}
