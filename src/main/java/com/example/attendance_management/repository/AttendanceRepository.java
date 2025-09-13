package com.example.attendance_management.repository;

import com.example.attendance_management.entity.AttendanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.Instant;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<AttendanceRecord, Long> {
    List<AttendanceRecord> findByEmployeeIdAndTimestampBetweenOrderByTimestampAsc(String employeeId, Instant from, Instant to);

    @Query("select a from AttendanceRecord a where a.employeeId = :emp and a.timestamp < :before order by a.timestamp desc")
    List<AttendanceRecord> findLastBefore(@Param("emp") String employeeId, @Param("before") Instant before);
}
