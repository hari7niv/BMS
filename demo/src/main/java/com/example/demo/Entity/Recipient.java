package com.example.demo.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import lombok.Data;

@Entity
@Data
public class Recipient {
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Id
    private Integer recipient_id;
    private String name;
    private Integer age;
    private String blood_group;
    private String status;
}