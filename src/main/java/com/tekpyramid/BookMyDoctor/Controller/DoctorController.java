package com.tekpyramid.BookMyDoctor.Controller;

import com.tekpyramid.BookMyDoctor.Entity.Doctor;
import com.tekpyramid.BookMyDoctor.Response.SuccessResponse;
import com.tekpyramid.BookMyDoctor.Service.Doctor.DoctorService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/app/doctor")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;


    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        List<Doctor> doctors = doctorService.getAllDoctors();
        return ResponseEntity.ok(doctors);
    }

    @PostMapping("/add")
    public ResponseEntity<SuccessResponse> addDoctor(@RequestBody Doctor doctor) {
        String savedDoctor = doctorService.saveDoctor(doctor);
        SuccessResponse response = new SuccessResponse();
        response.setMessage(savedDoctor);
        response.setError(false);
        response.setHttpStatus(HttpStatus.ACCEPTED);

        return new ResponseEntity<>(response, HttpStatus.ACCEPTED);
    }

    @PostMapping("/signup")
    public Map<String, String> signup(@RequestBody Doctor doctor) {
        Map<String, String> res = new HashMap<>();
        String msg = doctorService.signup(doctor);
        res.put("status", "success");
        res.put("message", msg);
        return res;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestParam String email,
                                     @RequestParam String password,
                                     HttpSession session) {

        Map<String, String> res = new HashMap<>();


        boolean success = doctorService.login(email, password);

        if (success) {

            doctorService.getDoctorByEmail(email).ifPresent(doctor ->
                    session.setAttribute("loggedInDoctor", doctor)
            );

            res.put("status", "success");
            res.put("message", "Doctor logged in successfully!");
        } else {
            res.put("status", "error");
            res.put("message", "Invalid credentials!");
        }

        return res;
    }


}
