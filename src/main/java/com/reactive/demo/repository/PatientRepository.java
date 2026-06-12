package com.reactive.demo.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import com.reactive.demo.model.Patient;
public interface PatientRepository
        extends ReactiveCrudRepository<Patient, Long> {
}
