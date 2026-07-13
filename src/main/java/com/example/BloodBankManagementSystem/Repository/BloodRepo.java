package com.example.BloodBankManagementSystem.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.BloodBankManagementSystem.Model.Blood;

@Repository
public interface BloodRepo extends MongoRepository<Blood, String> {

}
