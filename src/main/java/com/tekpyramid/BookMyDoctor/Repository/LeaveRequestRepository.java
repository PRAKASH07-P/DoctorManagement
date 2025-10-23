package com.tekpyramid.BookMyDoctor.Repository;

import com.tekpyramid.BookMyDoctor.Entity.Doctor;
import com.tekpyramid.BookMyDoctor.Entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest,Integer> {
        List<LeaveRequest> findByDoctor(Doctor doctor);
        List<LeaveRequest> findByStatus(String status);
}
