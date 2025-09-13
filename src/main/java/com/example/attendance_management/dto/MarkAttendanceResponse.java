package com.example.attendance_management.dto;

import lombok.Data;
import java.time.Instant;

@Data
public class MarkAttendanceResponse {
    private Long id;
    private String employeeId;
    private Instant timestamp;
    private String type;
    public MarkAttendanceResponse(Long id, String employeeId, Instant
            timestamp, String type) {
        this.id = id; this.employeeId = employeeId; this.timestamp =
                timestamp; this.type = type;
    }
}

