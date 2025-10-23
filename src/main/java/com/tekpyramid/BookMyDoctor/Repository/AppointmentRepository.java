package com.tekpyramid.BookMyDoctor.Repository;

import com.tekpyramid.BookMyDoctor.Entity.Appointment;
import com.tekpyramid.BookMyDoctor.Entity.Doctor;
import com.tekpyramid.BookMyDoctor.Entity.Patient;
import org.springframework.beans.PropertyValues;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment,Integer> {

    boolean existsByDoctorAndAppointmentDateAndTime(Doctor doctor, LocalDate appointmentDate, LocalTime time);
    boolean existsByPatientAndAppointmentDateAndTime(Patient patient, LocalDate appointmentDate, LocalTime time);
}
