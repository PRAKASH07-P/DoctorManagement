package com.tekpyramid.BookMyDoctor.Controller;

import com.tekpyramid.BookMyDoctor.Entity.Appointment;
import com.tekpyramid.BookMyDoctor.Entity.Doctor;
import com.tekpyramid.BookMyDoctor.Entity.Patient;
import com.tekpyramid.BookMyDoctor.Repository.AppointmentRepository;
import com.tekpyramid.BookMyDoctor.Repository.DoctorRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@RestController
@RequestMapping("/app/appointment")
@RequiredArgsConstructor
public class AppointmentController {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @PostMapping("/book")
    public String bookAppointment(@RequestParam int doctorId,
                                  @RequestParam String date,
                                  @RequestParam String time,
                                  HttpSession session) {

        Patient loggedInPatient = (Patient) session.getAttribute("loggedInPatient");
        if (loggedInPatient == null) {
            return "You must be logged in to book an appointment!";
        }

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));


        LocalDate appointmentDate = LocalDate.parse(date);
        LocalTime appointmentTime = LocalTime.parse(time);

        Appointment appointment = Appointment.builder()
                .appointmentDate(appointmentDate)
                .time(appointmentTime)
                .creatingDate(LocalDate.now())
                .doctor(doctor)
                .patient(loggedInPatient)
                .build();

        appointmentRepository.save(appointment);
        return "Appointment booked successfully!";
    }

}
