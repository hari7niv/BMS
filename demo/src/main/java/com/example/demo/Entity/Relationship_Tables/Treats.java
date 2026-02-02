package com.example.demo.Entity.Relationship_Tables;

import com.example.demo.Entity.Hospital;
import com.example.demo.Entity.Recipient;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import jakarta.persistence.GenerationType;

@Entity
@Data
public class Treats {
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Id
    private Integer treat_id;

    @ManyToOne
    @JoinColumn(name = "hospital_id", nullable = false)
    private Hospital hospital;

    @ManyToOne
    @JoinColumn(name = "recipient_id", nullable = false)
    private Recipient recipient;


}

// CREATE TABLE treats (
//     treat_id INT PRIMARY KEY AUTO_INCREMENT,
//     hospital_id INT,
//     recipient_id INT,
//     FOREIGN KEY (hospital_id) REFERENCES hospital(hospital_id),
//     FOREIGN KEY (recipient_id) REFERENCES recipient(recipient_id)
// );
