package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Data;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
@Data
public class Hospital {
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Id
    private Integer hospital_id;
    private String name;
    private String location;
    @Column(unique=true,nullable=false)
    private String  contact_no;
    private String emergency_level; 
}
