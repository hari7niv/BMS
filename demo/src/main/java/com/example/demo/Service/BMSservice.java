// package com.example.demo.Service;

// import java.util.List;

// import org.springframework.stereotype.Service;

// import com.example.demo.Entity.BMSentity;
// import com.example.demo.Repository.BMSrepository;

// @Service  
// public class BMSservice {
    
//     final BMSrepository bmsrepository;

//     BMSservice(BMSrepository bmsrepository){
//         this.bmsrepository = bmsrepository;
//     }

//     public BMSentity add(BMSentity bmsentity) {
//         return bmsrepository.save(bmsentity);
//     }

//     public List<BMSentity> getAll() {
//         return bmsrepository.findAll();
//     }
    
//     public BMSentity updateElement(int id,BMSentity bmsentity){
//         BMSentity exist = bmsrepository.findById(id).orElseThrow(() -> new RuntimeException("User Not Found"));
//         exist.setEmail(bmsentity.getEmail());
//         exist.setName(bmsentity.getName());
//         return  bmsrepository.save(exist);
//     }

//     public void DeteteElement(int id){
//         bmsrepository.deleteById(id);
//     }
// }