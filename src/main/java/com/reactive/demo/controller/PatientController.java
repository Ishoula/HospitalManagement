package com.reactive.demo.controller;

import com.reactive.demo.dto.AppointmentResponse;
import com.reactive.demo.dto.DoctorResponse;
import com.reactive.demo.dto.PatientRequest;
import com.reactive.demo.model.Patient;
import com.reactive.demo.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService service;

    @PostMapping
    public Mono<Patient> create(
            @RequestBody PatientRequest request){
        return service.create(request);
    }

    @GetMapping
    public Flux<Patient> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Mono<Patient> getById(
            @PathVariable Long id){
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public Mono<Void> delete(
            @PathVariable Long id){
        return service.delete(id);
    }

    @GetMapping("/doctors")
    public Flux<DoctorResponse> getAllDoctors(){
        return service.getAllDoctors();
    }

    @GetMapping("/doctors/{id}")
    public Mono<DoctorResponse> getDoctorById(
            @PathVariable Long id){
        return service.getDoctorById(id);
    }

    @GetMapping("/{patientId}/appointments")
    public Flux<AppointmentResponse> getAppointmentsByPatientId(
            @PathVariable Long patientId){
        return service.getAppointmentsByPatientId(patientId);
    }

    @PostMapping("/{patientId}/appointments")
    public Mono<AppointmentResponse> createAppointment(
            @PathVariable Long patientId,
            @RequestParam Long doctorId,
            @RequestParam String appointmentDate){
        return service.createAppointment(patientId, doctorId, appointmentDate);
    }
}