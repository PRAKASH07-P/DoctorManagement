package com.tekpyramid.BookMyDoctor.Service.Patient;

import com.tekpyramid.BookMyDoctor.Entity.Patient;
import jakarta.servlet.http.HttpSession;

public interface PatientService {
    String signup(Patient patient);

    String login(String email, String password, HttpSession session);
}
