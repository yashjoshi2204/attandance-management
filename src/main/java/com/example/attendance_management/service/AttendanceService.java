package com.example.attendance_management.service;


import com.example.attendance_management.entity.AttendanceRecord;
import com.example.attendance_management.repository.AttendanceRepository;
import com.example.attendance_management.exception.BadRequestException;
import com.example.attendance_management.dto.*;
import com.example.attendance_management.utils.TimeUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository repo;

    @Transactional
    public MarkAttendanceResponse mark(String employeeId) {
        if (employeeId == null || employeeId.isBlank()) throw new BadRequestException("employeeId required");

        List<AttendanceRecord> last = repo.findLastBefore(employeeId, Instant.now().plusSeconds(1));

        AttendanceRecord.Type nextType = AttendanceRecord.Type.IN;

        if (!last.isEmpty()) {
            AttendanceRecord.Type lastType = last.getFirst().getType();
            nextType = (lastType == AttendanceRecord.Type.IN) ?
                    AttendanceRecord.Type.OUT : AttendanceRecord.Type.IN;
        }

        AttendanceRecord rec = new AttendanceRecord(employeeId, Instant.now(), nextType);
        AttendanceRecord saved = repo.save(rec);

        return new MarkAttendanceResponse(saved.getId(),
                saved.getEmployeeId(), saved.getTimestamp(), saved.getType().name());
    }

    @Transactional(readOnly = true)
    public AttendanceRangeResponse getForRange(String employeeId, Instant from, Instant to) {

        if (employeeId == null || employeeId.isBlank()) throw new BadRequestException("employeeId required");

        if (from == null || to == null) throw new BadRequestException("from and to are required");

        if (to.isBefore(from)) throw new BadRequestException("to must be after from");

        List<AttendanceRecord> records =
                        repo.findByEmployeeIdAndTimestampBetweenOrderByTimestampAsc(employeeId, from, to);

        Map<LocalDate, List<AttendanceRecord>> byDay = records.stream()
                .collect(Collectors.groupingBy(r ->
                                r.getTimestamp().atZone(ZoneOffset.UTC).toLocalDate(), LinkedHashMap::new,
                        Collectors.toList()));

        List<AttendanceDaySummary> daySummaries = new ArrayList<>();
        long totalSecondsAll = 0L;

        for (Map.Entry<LocalDate, List<AttendanceRecord>> e : byDay.entrySet()) {
            LocalDate day = e.getKey();
            List<AttendanceRecord> recs = e.getValue();
            List<AttendanceDaySummary.AttendanceEntry> entries = new ArrayList<>();

            AttendanceRecord pendingIn = null;
            long totalSeconds = 0L;
            for (AttendanceRecord r : recs) {
                if (r.getType() == AttendanceRecord.Type.IN) {
                    pendingIn = r;
                } else {
                    if (pendingIn != null) {
                        long seconds = Duration.between(pendingIn.getTimestamp(), r.getTimestamp()).getSeconds();

                        if (seconds < 0) seconds = 0;
                        entries.add(new
                                AttendanceDaySummary.AttendanceEntry(pendingIn.getTimestamp(),
                                r.getTimestamp(), seconds));
                        totalSeconds += seconds;
                        pendingIn = null;
                    }
                }
            }

            if (pendingIn != null) {
                Instant closeAt = to;
                long seconds = Duration.between(pendingIn.getTimestamp(), closeAt).getSeconds();

                if (seconds < 0) seconds = 0;
                entries.add(new AttendanceDaySummary.AttendanceEntry(pendingIn.getTimestamp(), closeAt, seconds));

                totalSeconds += seconds;
            }
            totalSecondsAll += totalSeconds;
            daySummaries.add(new AttendanceDaySummary(day.toString(), entries, TimeUtils.formatDuration(totalSeconds), totalSeconds));
        }
        AttendanceRangeResponse resp = new AttendanceRangeResponse(employeeId, from.toString(), to.toString(),
                daySummaries, TimeUtils.formatDuration(totalSecondsAll), totalSecondsAll);
        return resp;
    }
}


