package com.thanhnguyen.patientservice.service;

import com.thanhnguyen.patientservice.dto.PatientRequest;
import com.thanhnguyen.patientservice.dto.PatientResponse;

import java.util.List;

public interface PatientService {

    List<PatientResponse> getAllPatient();

    PatientResponse getPatientById(Long id);

    PatientResponse createPatient(PatientRequest request);
}
