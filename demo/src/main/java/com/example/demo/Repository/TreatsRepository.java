package com.example.demo.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entity.Relationship_Tables.Treats;
public interface TreatsRepository extends JpaRepository<Treats,Integer>{

}
