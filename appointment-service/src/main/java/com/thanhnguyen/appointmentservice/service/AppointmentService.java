package com.thanhnguyen.appointmentservice.service;

import com.thanhnguyen.appointmentservice.dto.AppointmentRequest;
import com.thanhnguyen.appointmentservice.dto.AppointmentResponse;

import java.util.List;

public interface AppointmentService {

    List<AppointmentResponse> getAllAppointments();

    AppointmentResponse getAppointmentById(Long id);

    AppointmentResponse createAppointment(AppointmentRequest request);
}
