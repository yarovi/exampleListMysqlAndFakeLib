package com.bootcamp.example_app1.controller;

import com.bootcamp.example_app1.Patient;
import com.bootcamp.example_app1.repository.PatientRepository;
import com.bootcamp.example_app1.service.PatientService;
import com.github.javafaker.Faker;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;
import java.util.Random;

@RestController
@RequestMapping("/patients")
public class PatientController {

    private final PatientRepository repository;
    private final Faker faker = new Faker(new Locale("es"));
    private final Random random = new Random();

    Logger log = LoggerFactory.getLogger(PatientController.class);

    @Autowired
    private PatientService patientService;

    public PatientController(PatientRepository repository) {
        this.repository = repository;
    }

    // GET: listar todos los pacientes
    @GetMapping
    public java.util.List<Patient> getAll() {
        log.info("Aqui  nos llega una petición");
        return patientService.getAll();
    }

    // POST: crear paciente fake
    @PostMapping("/fake")
    public Patient createFakePatient() {
        Patient patient = Patient.builder()
                .fullName(faker.name().fullName())
                .document(faker.number().digits(8))
                .age(18 + random.nextInt(70))
                .gender(random.nextBoolean() ? "M" : "F")
                .build();
        return repository.save(patient);
    }
}
