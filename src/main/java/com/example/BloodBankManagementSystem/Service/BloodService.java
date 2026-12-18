package com.example.BloodBankManagementSystem.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.BloodBankManagementSystem.Model.Blood;
import com.example.BloodBankManagementSystem.Repository.BloodRepo;

@Service
public class BloodService {

    @Autowired
    BloodRepo repo;

    // POST
    public Blood addBlood(Blood blood) {
        return repo.save(blood);
    }

    // GET ALL
    public List<Blood> getAllBlood() {
        return repo.findAll();
    }

    // GET BY ID
    public Blood getBloodById(String id) {
        return repo.findById(id).orElse(null);
    }

    // UPDATE
    public Blood updateBlood(String id, Blood emp) {

        Blood blood = repo.findById(id).orElse(null);

        if (blood != null) {

            blood.setDonorname(emp.getDonorname());
            blood.setDob(emp.getDob());
            blood.setPhoneno(emp.getPhoneno());
            blood.setEmail(emp.getEmail());
            blood.setBloodgroup(emp.getBloodgroup());
            blood.setAddress(emp.getAddress());
            blood.setPincode(emp.getPincode());
            blood.setCity(emp.getCity());
            blood.setGender(emp.getGender());
            blood.setDisease(emp.getDisease());
            blood.setWeight(emp.getWeight());

            return repo.save(blood);
        }

        return null;
    }

    // DELETE
    public void deleteBlood(String id) {
        repo.deleteById(id);
    }
}
