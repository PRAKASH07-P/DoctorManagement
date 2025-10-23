package com.tekpyramid.BookMyDoctor.Service;

import com.tekpyramid.BookMyDoctor.Entity.Patient;
import com.tekpyramid.BookMyDoctor.Entity.Role;
import com.tekpyramid.BookMyDoctor.Repository.PatientRepository;
import com.tekpyramid.BookMyDoctor.Repository.RoleRepository;
import com.tekpyramid.BookMyDoctor.Service.Patient.PatientService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    private final RoleRepository roleRepository;

    @Override
    public String signup(Patient patient) {
        Optional<Patient> existingPatient = patientRepository.findByEmail(patient.getEmail());
        if (existingPatient.isPresent()) {
            return "Email already registered!";
        }

        Role role = roleRepository.findByRoleName("PATIENT");
        if (role == null) {
            role = Role.builder()
                    .roleName("PATIENT")
                    .build();
            role = roleRepository.save(role);
        }

        patient.setRole(role);
        patientRepository.save(patient);
        return "Signup successful!";
    }
    @Override
    public String login(String email, String password, HttpSession session) {
        Optional<Patient> optionalPatient = patientRepository.findByEmail(email);
        if (optionalPatient.isPresent()) {
            Patient patient = optionalPatient.get();
            if (patient.getPassword().equals(password)) {
                // store patient in session
                session.setAttribute("loggedInPatient", patient);
                return "Login successful!";
            } else {
                return "Incorrect password!";
            }
        }
        return "Email not registered!";
    }
}
