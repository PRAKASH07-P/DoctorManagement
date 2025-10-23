package com.tekpyramid.BookMyDoctor.Service.LeaveReq;

import com.tekpyramid.BookMyDoctor.Entity.Doctor;
import com.tekpyramid.BookMyDoctor.Entity.LeaveRequest;
import com.tekpyramid.BookMyDoctor.Repository.DoctorRepository;
import com.tekpyramid.BookMyDoctor.Repository.LeaveRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveReqServiceImpl implements LeaveReqService {

    private final DoctorRepository doctorRepository;

    private final LeaveRequestRepository leaveRequestRepository;

    @Override
    public String saveLeaveRequest(int doctorId, LeaveRequest leaveRequest) {

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found with ID: " + doctorId));

        leaveRequest.setDoctor(doctor);

        leaveRequestRepository.save(leaveRequest);
        return "Leave request added successfully for Doctor ID: " + doctorId;
    }

    @Override
    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequestRepository.findAll();
    }

    @Override
    public String approveLeave(Integer leaveId) {
        LeaveRequest leave = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));

        leave.setStatus("APPROVED");
        leaveRequestRepository.save(leave);

        return "Leave approved successfully!";

    }

    @Override
    public String rejectLeave(Integer leaveId) {
        LeaveRequest leave = leaveRequestRepository.findById(leaveId)
                .orElseThrow(() -> new RuntimeException("Leave request not found"));

        leave.setStatus("REJECTED");
        leaveRequestRepository.save(leave);

        return "Leave rejected successfully!";
    }
}
