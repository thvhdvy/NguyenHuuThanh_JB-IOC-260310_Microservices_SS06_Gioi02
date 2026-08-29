package com.thanhnguyen.patientservice.service.impl;

import com.thanhnguyen.patientservice.dto.PatientRequest;
import com.thanhnguyen.patientservice.dto.PatientResponse;
import com.thanhnguyen.patientservice.entity.Patient;
import com.thanhnguyen.patientservice.exception.PatientNotFoundException;
import com.thanhnguyen.patientservice.mapper.PatientMapper;
import com.thanhnguyen.patientservice.repository.PatientRepository;
import com.thanhnguyen.patientservice.service.PatientService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public List<PatientResponse> getAllPatient() {
        return patientRepository.findAll()
                .stream()
                .map(PatientMapper::toResponse)
                .toList();
    }

    @Override
    public PatientResponse getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with id: " + id));
        return PatientMapper.toResponse(patient);
    }

    @Override
    public PatientResponse createPatient(PatientRequest request) {
        Patient patient = PatientMapper.toEntity(request);
        Patient savedPatient = patientRepository.save(patient);
        return PatientMapper.toResponse(savedPatient);
    }
}
