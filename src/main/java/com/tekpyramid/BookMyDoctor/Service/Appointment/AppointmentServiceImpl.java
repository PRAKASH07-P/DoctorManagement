package com.tekpyramid.BookMyDoctor.Service.Appointment;
import com.tekpyramid.BookMyDoctor.Entity.Appointment;
import com.tekpyramid.BookMyDoctor.Entity.Doctor;
import com.tekpyramid.BookMyDoctor.Entity.Patient;
import com.tekpyramid.BookMyDoctor.Repository.AppointmentRepository;
import com.tekpyramid.BookMyDoctor.Repository.DoctorRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class AppointmentServiceImpl implements AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public String bookAppointment(int doctorId, String date, LocalTime time, HttpSession session) {
        Patient loggedInPatient = (Patient) session.getAttribute("loggedInPatient");
        if (loggedInPatient == null) {
            return "You must be logged in to book an appointment!";
        }



        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        LocalDate appointmentDate = LocalDate.parse(date);
        LocalTime appointmentTime = time;
        boolean isDoctorBusy = appointmentRepository
                .existsByDoctorAndAppointmentDateAndTime(doctor, appointmentDate, appointmentTime);

        if (isDoctorBusy) {
            return "Doctor is busy at this time. Please choose another time.";
        }
        boolean isPatientAlreadyBooked = appointmentRepository
                .existsByPatientAndAppointmentDateAndTime(loggedInPatient, appointmentDate, appointmentTime);

        if (isPatientAlreadyBooked) {
            return "You already have an appointment at this time!";
        }

        Appointment appointment = Appointment.builder()
                .appointmentDate(appointmentDate)
                .time(time)
                .creatingDate(LocalDate.now())
                .doctor(doctor)
                .patient(loggedInPatient)
                .build();

        appointmentRepository.save(appointment);
        return "Appointment booked successfully!";
    }


}
