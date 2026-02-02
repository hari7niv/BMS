package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.Entity.Blood_Bank;
import java.util.List;
public interface BloodBankRepository  extends JpaRepository<Blood_Bank,Integer>{
    @Query("SELECT b.name FROM Blood_Bank b")
    List<String> findAllBankNames();
}
