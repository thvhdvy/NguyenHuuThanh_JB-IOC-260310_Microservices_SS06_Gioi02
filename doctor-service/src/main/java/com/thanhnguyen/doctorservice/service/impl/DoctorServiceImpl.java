package com.thanhnguyen.doctorservice.service.impl;

import com.thanhnguyen.doctorservice.dto.DoctorRequest;
import com.thanhnguyen.doctorservice.dto.DoctorResponse;
import com.thanhnguyen.doctorservice.dto.DoctorSummaryResponse;
import com.thanhnguyen.doctorservice.entity.Doctor;
import com.thanhnguyen.doctorservice.exception.DoctorNotFoundException;
import com.thanhnguyen.doctorservice.mapper.DoctorMapper;
import com.thanhnguyen.doctorservice.repository.DoctorRepository;
import com.thanhnguyen.doctorservice.service.DoctorService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    @Override
    public List<DoctorSummaryResponse> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(DoctorMapper::toSummaryResponse)
                .toList();
    }

    @Override
    public DoctorResponse getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new DoctorNotFoundException("Doctor not found with id: " + id));
        return DoctorMapper.toResponse(doctor);
    }

    @Override
    public DoctorResponse createDoctor(DoctorRequest request) {
        Doctor doctor = DoctorMapper.toEntity(request);
        Doctor savedDoctor = doctorRepository.save(doctor);
        return DoctorMapper.toResponse(savedDoctor);
    }
}
