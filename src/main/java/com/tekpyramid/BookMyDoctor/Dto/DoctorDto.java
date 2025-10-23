package com.tekpyramid.BookMyDoctor.Dto;

import lombok.Data;

import java.util.List;

@Data
public class DoctorDto {

    private String doctorName;
    private String specialization;
    private double rating;


    private List<AppointmentDto> appointments;
    private List<LeaveReqDto> leaveRequests;
}
