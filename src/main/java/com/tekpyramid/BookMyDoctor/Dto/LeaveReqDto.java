package com.tekpyramid.BookMyDoctor.Dto;

import lombok.Data;

@Data
public class LeaveReqDto {
    private Long leaveId;
    private String startDate;
    private String endDate;
    private String reason;
    private String status;
}
