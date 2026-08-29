package com.thanhnguyen.appointmentservice.mapper;

import com.thanhnguyen.appointmentservice.dto.AppointmentRequest;
import com.thanhnguyen.appointmentservice.dto.AppointmentResponse;
import com.thanhnguyen.appointmentservice.dto.AppointmentStatus;
import com.thanhnguyen.appointmentservice.entity.Appointment;

public class AppointmentMapper {

    private AppointmentMapper() {
    }

    public static Appointment toEntity(AppointmentRequest request) {
        return Appointment.builder()
                .patientId(request.getPatientId())
                .doctorId(request.getDoctorId())
                .appointmentDate(request.getAppointmentDate())
                .reason(request.getReason())
                .status(AppointmentStatus.PENDING.name())
                .build();
    }

    public static AppointmentResponse toResponse(Appointment appointment) {
        return AppointmentResponse.builder()
                .id(appointment.getId())
                .patientId(appointment.getPatientId())
                .doctorId(appointment.getDoctorId())
                .appointmentDate(appointment.getAppointmentDate())
                .reason(appointment.getReason())
                .status(appointment.getStatus())
                .build();
    }
}
