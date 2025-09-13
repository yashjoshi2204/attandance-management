package com.example.attendance_management.utils;

import java.time.Duration;

public class TimeUtils {
    public static String formatDuration(long totalSeconds) {
        Duration d = Duration.ofSeconds(totalSeconds);
        long hours = d.toHours();
        long minutes = d.minusHours(hours).toMinutes();
        long seconds =
                d.minusHours(hours).minusMinutes(minutes).getSeconds();
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }
}
