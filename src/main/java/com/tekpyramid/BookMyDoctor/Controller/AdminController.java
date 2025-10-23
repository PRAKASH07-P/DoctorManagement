package com.tekpyramid.BookMyDoctor.Controller;

import com.tekpyramid.BookMyDoctor.Entity.Admin;
import com.tekpyramid.BookMyDoctor.Entity.Doctor;
import com.tekpyramid.BookMyDoctor.Service.Admin.AdminServiceImpl;
import com.tekpyramid.BookMyDoctor.Service.Doctor.DoctorServiceImpl;
import com.tekpyramid.BookMyDoctor.Service.LeaveReq.LeaveReqServiceImpl;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/app/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminServiceImpl adminService;
    private final DoctorServiceImpl doctorService;
    private final LeaveReqServiceImpl leaveReqService;

    @PostMapping("/signup")
    public String signup(@RequestBody Admin admin) {
        return adminService.signup(admin);
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestParam("username") String username, @RequestParam("password") String password, HttpSession session) {
        // example login logic
        if(username.equals("admin") && password.equals("admin123")){
            session.setAttribute("loggedInAdmin", true);
            Map<String, String> res = new HashMap<>();
            res.put("status", "success");
            res.put("message", "Admin logged in successfully!");
            return res;
        }
        Map<String, String> res = new HashMap<>();
        res.put("status", "error");
        res.put("message", "Invalid credentials!");
        return res;
    }


    @GetMapping("/doctors")
    public Object getAllDoctors(HttpSession session) {
        Boolean loggedInAdmin = (Boolean) session.getAttribute("loggedInAdmin");
        if (loggedInAdmin == null || !loggedInAdmin) {
            Map<String, String> res = new HashMap<>();
            res.put("status", "error");
            res.put("message", "You must be logged in as admin!");
            return res;
        }

        return doctorService.getAllDoctors();
    }

    @PostMapping("/logout")
    public Map<String, String> logout(HttpSession session) {
        session.invalidate();

        Map<String, String> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "Admin logged out successfully!");

        return response;
    }

    @PostMapping("/approve/{id}")
    public Map<String, String> approveLeave(@PathVariable("id") Integer leaveId) {
        String msg = leaveReqService.approveLeave(leaveId);
        Map<String, String> res = new HashMap<>();
        res.put("status", "success");
        res.put("message", msg);
        return res;
    }

    @PostMapping("/reject/{id}")
    public Map<String, String> rejectLeave(@PathVariable("id") Integer leaveId) {
        String msg = leaveReqService.rejectLeave(leaveId);
        Map<String, String> res = new HashMap<>();
        res.put("status", "success");
        res.put("message", msg);
        return res;
    }
}
