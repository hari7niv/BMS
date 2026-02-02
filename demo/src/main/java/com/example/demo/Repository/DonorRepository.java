package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Donor;

public interface DonorRepository extends JpaRepository<Donor,Integer>{

}
