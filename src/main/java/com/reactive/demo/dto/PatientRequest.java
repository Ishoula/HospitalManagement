package com.reactive.demo.dto;

import lombok.*;

@Data
public class PatientRequest {
    private String name;
    private Integer age;
    private String gender;
    private String phone;
    private String address;
}