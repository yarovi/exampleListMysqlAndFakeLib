package com.bootcamp.example_app1.repository;

import com.bootcamp.example_app1.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
