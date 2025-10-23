package com.tekpyramid.BookMyDoctor.Service.Appointment;

import jakarta.servlet.http.HttpSession;

import java.time.LocalTime;

public interface AppointmentService {
    String bookAppointment(int doctorId, String date, LocalTime time, HttpSession session);
}
