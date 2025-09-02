package com.bootcamp.example_app1.service;

import com.bootcamp.example_app1.Patient;
import com.bootcamp.example_app1.repository.PatientRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    Logger log = LoggerFactory.getLogger(PatientService.class);
    @Autowired
    private PatientRepository patientRepository;

    public List<Patient> getAll(){

        log.info("Aqui a aplicamos una logica");
        return patientRepository.findAll();
    }
}
