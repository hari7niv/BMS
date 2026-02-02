package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Relationship_Tables.Supply;
    
public interface SupplyRepository extends JpaRepository<Supply,Integer>{

}



