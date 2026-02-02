// package com.example.demo.Controller;

// import java.util.List;

// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RestController;

// import com.example.demo.Entity.BMSentity;
// import com.example.demo.Service.BMSservice;


// @RestController
// public class BMSController {
    
//     final BMSservice bmsservice;

//     BMSController(BMSservice bmsservice){
//         this.bmsservice = bmsservice;
//     }
    

//     @PostMapping("/add")
//     public BMSentity add(@RequestBody BMSentity bmsentity) {
//         return bmsservice.add(bmsentity);
//     }

//     @GetMapping("/get")
//     public List<BMSentity> getAll() {
//         return bmsservice.getAll();
//     }

//     @PutMapping("/update/{id}")
//     public BMSentity updateElement(@RequestBody BMSentity bmSentity,@PathVariable int id){
//         return bmsservice.updateElement(id, bmSentity);
//     }
    
//     @DeleteMapping("/delete/{id}")
//     public void DeleteElement(@PathVariable int id){
//         bmsservice.DeteteElement(id);
//     }
// }