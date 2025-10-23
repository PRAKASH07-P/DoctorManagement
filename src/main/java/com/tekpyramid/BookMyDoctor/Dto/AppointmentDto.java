package com.tekpyramid.BookMyDoctor.Dto;

import lombok.Data;

@Data
public class AppointmentDto {
    private int appointmentId;
    private String patientName;
    private String date;
    private String time;
}
