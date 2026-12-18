package com.example.BloodBankManagementSystem.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.BloodBankManagementSystem.Model.Blood;
import com.example.BloodBankManagementSystem.Service.BloodService;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5501")
public class BloodController {

    @Autowired
    BloodService ser;

    // POST
    @PostMapping("/post")
    public Blood createBlood(@RequestBody Blood blood) {
        return ser.addBlood(blood);
    }

    // GET ALL
    @GetMapping("/get")
    public List<Blood> getAllBlood() {
        return ser.getAllBlood();
    }

    // GET BY ID
    @GetMapping("/get/{id}")
    public Blood getBloodById(@PathVariable String id) {
        return ser.getBloodById(id);
    }

    // UPDATE
    @PutMapping("/put/{id}")
    public Blood updateBlood(@PathVariable String id,
                             @RequestBody Blood blood) {
        return ser.updateBlood(id, blood);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteBlood(@PathVariable String id) {
        ser.deleteBlood(id);
        return "Blood Donor Deleted Successfully";
    }
}