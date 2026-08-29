package com.thanhnguyen.appointmentservice.service.impl;

import com.thanhnguyen.appointmentservice.dto.AppointmentRequest;
import com.thanhnguyen.appointmentservice.dto.AppointmentResponse;
import com.thanhnguyen.appointmentservice.entity.Appointment;
import com.thanhnguyen.appointmentservice.exception.AppointmentNotFoundException;
import com.thanhnguyen.appointmentservice.exception.InvalidAppointmentException;
import com.thanhnguyen.appointmentservice.mapper.AppointmentMapper;
import com.thanhnguyen.appointmentservice.repository.AppointmentRepository;
import com.thanhnguyen.appointmentservice.service.AppointmentService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@AllArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final RestTemplate restTemplate;

    @Override
    public List<AppointmentResponse> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    @Override
    public AppointmentResponse getAppointmentById(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new AppointmentNotFoundException("Appointment not found with id: " + id));
        return AppointmentMapper.toResponse(appointment);
    }

    @Override
    public AppointmentResponse createAppointment(AppointmentRequest request) {
        validatePatientAndDoctor(request.getPatientId(), request.getDoctorId());
        Appointment appointment = AppointmentMapper.toEntity(request);
        Appointment savedAppointment = appointmentRepository.save(appointment);
        return AppointmentMapper.toResponse(savedAppointment);
    }

    private void validatePatientAndDoctor(Long patientId, Long doctorId)
    {
        try {
            restTemplate.getForEntity("http://patient-service/api/v1/patients/" + patientId, Object.class);
        } catch (HttpClientErrorException.NotFound ex)
        {
            throw new InvalidAppointmentException("Patient not found with id: " + patientId);
        }
        try {
            restTemplate.getForEntity("http://doctor-service/api/v1/doctors/" + doctorId, Object.class);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new InvalidAppointmentException("Doctor not found with id: " + doctorId);
        }
    }
}
