package com.reactive.demo.service;

import com.reactive.demo.dto.AppointmentResponse;
import com.reactive.demo.dto.DoctorResponse;
import com.reactive.demo.dto.PatientRequest;
import com.reactive.demo.model.Patient;
import com.reactive.demo.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository repository;
    private final WebClient doctorWebClient;
    private final WebClient appointmentWebClient;

    public Mono<Patient> create(PatientRequest request) {

        Patient patient = Patient.builder()
                .name(request.getName())
                .age(request.getAge())
                .gender(request.getGender())
                .phone(request.getPhone())
                .address(request.getAddress())
                .build();

        return repository.save(patient);
    }

    public Flux<Patient> getAll() {
        return repository.findAll();
    }

    public Mono<Patient> getById(Long id) {
        return repository.findById(id);
    }

    public Mono<Void> delete(Long id) {
        return repository.deleteById(id);
    }

    public Flux<DoctorResponse> getAllDoctors() {
        return doctorWebClient.get()
                .uri("/api/doctors")
                .retrieve()
                .bodyToFlux(DoctorResponse.class);
    }

    public Mono<DoctorResponse> getDoctorById(Long id) {
        return doctorWebClient.get()
                .uri("/api/doctors/{id}", id)
                .retrieve()
                .bodyToMono(DoctorResponse.class);
    }

    public Flux<AppointmentResponse> getAppointmentsByPatientId(Long patientId) {
        return appointmentWebClient.get()
                .uri("/api/appointments/patient/{patientId}", patientId)
                .retrieve()
                .bodyToFlux(AppointmentResponse.class);
    }

    public Mono<AppointmentResponse> createAppointment(Long patientId, Long doctorId, String appointmentDate) {
        return appointmentWebClient.post()
                .uri("/api/appointments")
                .bodyValue(Map.of(
                        "patientId", patientId,
                        "doctorId", doctorId,
                        "appointmentDate", appointmentDate
                ))
                .retrieve()
                .bodyToMono(AppointmentResponse.class);
    }
}