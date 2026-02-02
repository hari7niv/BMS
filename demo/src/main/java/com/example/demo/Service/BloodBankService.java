package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Blood_Bank;
import com.example.demo.Repository.BloodBankRepository;

@Service
public class BloodBankService {

    final BloodBankRepository bloodBankRepository;

    public BloodBankService(BloodBankRepository bloodBankRepository) {
        this.bloodBankRepository = bloodBankRepository;
    }

    public Blood_Bank registerBank(Blood_Bank bank){
        return bloodBankRepository.save(bank);
    }

    public List<String> get_bankList(){
        return bloodBankRepository.findAllBankNames();
    }
    public Blood_Bank get_bank(Integer id){
        return bloodBankRepository.findById(id).orElseThrow();
    }
}
