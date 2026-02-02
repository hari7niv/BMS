package com.example.demo.Entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Donor {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer donar_id;
    private String name;
    private Integer age;
    private String gender;
    private String blood_group;
    private String phone_number;
    private LocalDate last_donated_date;
    private Boolean eligibility_status;
}
