package com.example.attendance_management.controller;

import com.example.attendance_management.dto.AttendanceRangeResponse;
import com.example.attendance_management.dto.MarkAttendanceResponse;
import com.example.attendance_management.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService service;

    @PostMapping("/mark")
    public ResponseEntity<MarkAttendanceResponse> mark(@RequestParam String employeeId) {
        return ResponseEntity.ok(service.mark(employeeId));
    }

    @GetMapping()
    public ResponseEntity<AttendanceRangeResponse> getRange(
            @RequestParam String employeeId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant to
    ) {
        return ResponseEntity.ok(service.getForRange(employeeId, from, to));
    }
}

