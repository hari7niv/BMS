package com.example.demo.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.Relationship_Tables.Donation;
public interface DonationRepository extends JpaRepository<Donation,Integer>{ 

}
