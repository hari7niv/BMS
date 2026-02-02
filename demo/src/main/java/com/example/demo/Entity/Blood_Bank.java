package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Blood_Bank {
    
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Id
    private Integer bank_id;

    private String name;
    private String location;
    @Column(unique=true,nullable=false)
    private String bank_pno;
    @Column(unique=true,nullable=false)
    private String license_number;
}