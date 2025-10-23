package com.tekpyramid.BookMyDoctor.Controller;

import com.tekpyramid.BookMyDoctor.Entity.Patient;
import com.tekpyramid.BookMyDoctor.Service.Patient.PatientService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/app/patient")
@RequiredArgsConstructor
public class PatientController {


    private final PatientService patientService;

    @PostMapping("/signup")
    public String signup(@RequestBody Patient patient) {
        return patientService.signup(patient);
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session) {
        return patientService.login(email, password, session);
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "Admin logged out successfully!";
    }
}
