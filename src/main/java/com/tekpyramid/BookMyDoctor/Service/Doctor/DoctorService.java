package com.tekpyramid.BookMyDoctor.Service.Doctor;

import com.tekpyramid.BookMyDoctor.Entity.Doctor;

import java.util.List;
import java.util.Optional;

public interface DoctorService {
    List<Doctor> getAllDoctors();
    String saveDoctor(Doctor doctor);
    String signup(Doctor doctor);


    boolean login(String email, String password);

    Optional<Doctor> getDoctorByEmail(String email);
}
