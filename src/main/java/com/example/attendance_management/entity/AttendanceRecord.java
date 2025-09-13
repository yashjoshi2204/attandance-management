package com.example.attendance_management.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "attendance_record", indexes = {
        @Index(name = "idx_employee_timestamp", columnList = "employee_id, timestamp")},
        uniqueConstraints = {@UniqueConstraint(columnNames = {"employee_id", "timestamp"})})
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AttendanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

        @Column(name = "employee_id", nullable = false)
        private String employeeId;

        @Column(name = "timestamp", nullable = false)
        private Instant timestamp;

        @Column(name = "type", nullable = false)
        @Enumerated(EnumType.STRING)
        private Type type;

        public enum Type { IN, OUT }
        public AttendanceRecord(String employeeId, Instant timestamp, Type type) {
            this.employeeId = employeeId;
            this.timestamp = timestamp;
            this.type = type;
        }
}

