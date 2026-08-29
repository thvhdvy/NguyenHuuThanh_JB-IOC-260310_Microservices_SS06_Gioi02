package com.thanhnguyen.doctorservice.mapper;

import com.thanhnguyen.doctorservice.dto.DoctorRequest;
import com.thanhnguyen.doctorservice.dto.DoctorResponse;
import com.thanhnguyen.doctorservice.dto.DoctorSummaryResponse;
import com.thanhnguyen.doctorservice.entity.Doctor;

public class DoctorMapper {

    private DoctorMapper() {
    }

    public static Doctor toEntity(DoctorRequest request) {
        return Doctor.builder()
                .name(request.getName())
                .specialization(request.getSpecialization())
                .experienceYears(request.getExperienceYears())
                .email(request.getEmail())
                .status(request.getStatus())
                .build();
    }

    public static DoctorResponse toResponse(Doctor doctor) {
        return DoctorResponse.builder()
                .id(doctor.getId())
                .name(doctor.getName())
                .specialization(doctor.getSpecialization())
                .experienceYears(doctor.getExperienceYears())
                .email(doctor.getEmail())
                .status(doctor.getStatus())
                .build();
    }

    public static DoctorSummaryResponse toSummaryResponse(Doctor doctor) {
        return DoctorSummaryResponse.builder()
                .id(doctor.getId())
                .name(doctor.getName())
                .specialization(doctor.getSpecialization())
                .build();
    }
}
