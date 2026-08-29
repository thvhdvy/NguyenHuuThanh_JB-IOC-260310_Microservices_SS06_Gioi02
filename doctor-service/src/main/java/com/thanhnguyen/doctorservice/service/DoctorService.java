package com.thanhnguyen.doctorservice.service;

import com.thanhnguyen.doctorservice.dto.DoctorRequest;
import com.thanhnguyen.doctorservice.dto.DoctorResponse;
import com.thanhnguyen.doctorservice.dto.DoctorSummaryResponse;

import java.util.List;

public interface DoctorService {

    List<DoctorSummaryResponse> getAllDoctors();

    DoctorResponse getDoctorById(Long id);

    DoctorResponse createDoctor(DoctorRequest request);
}
