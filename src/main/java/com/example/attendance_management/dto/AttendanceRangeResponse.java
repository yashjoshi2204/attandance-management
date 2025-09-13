package com.example.attendance_management.dto;

import lombok.Data;
import java.util.List;

@Data
public class AttendanceRangeResponse {
    private String employeeId;
    private String from;
    private String to;
    private List<AttendanceDaySummary> days;
    private String totalDuration;
    private long totalSeconds;

    public AttendanceRangeResponse(String employeeId, String from, String to,
                                   List<AttendanceDaySummary> days,
                                   String totalDuration, long totalSeconds) {
        this.employeeId = employeeId;
        this.from = from;
        this.to = to;
        this.days = days;
        this.totalDuration = totalDuration;
        this.totalSeconds = totalSeconds;
    }
}
