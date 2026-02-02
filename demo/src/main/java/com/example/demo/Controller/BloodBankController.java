package com.example.demo.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Blood_Bank;
import com.example.demo.Service.BloodBankService;
@RestController
public class BloodBankController {

    final BloodBankService service;
    public BloodBankController(BloodBankService service){
        this.service = service;
    }


    @PostMapping("/blood-banks")
    public Blood_Bank register_bank(@RequestBody Blood_Bank bank){
        return service.registerBank(bank);
    }

    @GetMapping("/blood-banks")
    public List<String> get_banks(){
        return service.get_bankList();
    }

    @GetMapping("/blood-banks/{id}")
    public Blood_Bank get_bank(@PathVariable Integer id){
        return service.get_bank(id);
    }
    

}
