package com.example.attendance_management.dto;

import lombok.Data;
import java.time.Instant;
import java.util.List;

@Data
public class AttendanceDaySummary {
    private String date;
    private List<AttendanceEntry> entries;
    private String totalDuration;
    private long totalSeconds;

    public AttendanceDaySummary(String date, List<AttendanceEntry> entries, String totalDuration, long totalSeconds) {
        this.date = date;
        this.entries = entries;
        this.totalDuration = totalDuration;
        this.totalSeconds = totalSeconds;
    }

    @Data
    public static class AttendanceEntry {
        private Instant in;
        private Instant out;
        private long seconds;

        public AttendanceEntry(Instant in, Instant out, long seconds) {
            this.in = in;
            this.out = out;
            this.seconds = seconds;
        }
    }
}