package com.tekpyramid.BookMyDoctor.Controller;

import com.tekpyramid.BookMyDoctor.Entity.Doctor;
import com.tekpyramid.BookMyDoctor.Entity.LeaveRequest;
import com.tekpyramid.BookMyDoctor.Service.LeaveReq.LeaveReqServiceImpl;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/leave")
@RequiredArgsConstructor
public class LeaveRequestController {

    private final LeaveReqServiceImpl leaveReqService;

    @PostMapping("/add/{id}")
    public Map<String, String> addLeave(@PathVariable("id") int doctorId,
                                        @RequestBody LeaveRequest leaveRequest,
                                        HttpSession session) {

        Map<String, String> res = new HashMap<>();


        Doctor loggedInDoctor = (Doctor) session.getAttribute("loggedInDoctor");
        if (loggedInDoctor == null || loggedInDoctor.getDoctorId() != doctorId) {
            res.put("status", "error");
            res.put("message", "You must be logged in as the correct doctor to apply leave!");
            return res;
        }


        String msg = leaveReqService.saveLeaveRequest(doctorId, leaveRequest);

        res.put("status", "success");
        res.put("message", msg);
        return res;
    }

    @GetMapping("/all")
    public List<LeaveRequest> getAllLeaves() {
        return leaveReqService.getAllLeaveRequests();
    }


}
