package com.healthcare;

import java.time.LocalDate;
import java.util.*;

public class DoctorRepository {
    private Map<String, List<LocalDate>> doctorSchedule;

    public DoctorRepository() {
        doctorSchedule = new HashMap<>();
        doctorSchedule.put("DOC101", Arrays.asList(LocalDate.of(2025, 4, 10), LocalDate.of(2025, 4, 15)));
        doctorSchedule.put("DOC102", Arrays.asList(LocalDate.of(2025, 4, 12)));
    }

    public boolean isDoctorAvailable(String doctorId, LocalDate date) {
        List<LocalDate> dates = doctorSchedule.get(doctorId);
        return dates != null && dates.contains(date);
    }
}

