package com.tekpyramid.BookMyDoctor.Service.LeaveReq;

import com.tekpyramid.BookMyDoctor.Entity.LeaveRequest;

import java.util.List;

public interface LeaveReqService {
    String saveLeaveRequest(int doctorId,LeaveRequest leaveRequest);

    List<LeaveRequest> getAllLeaveRequests();

    String approveLeave(Integer leaveId);

    String rejectLeave(Integer leaveId);
}
