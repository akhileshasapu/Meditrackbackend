package com.meditrack.dto;

import com.meditrack.entity.AppUser;
import lombok.Data;

import java.util.List;

@Data
public class MedicineRequestDTO {
    private String name;
    private String dosage;
    private String instructions;
    private List<String> intakeTimes;
    private boolean alarmEnabled;
    private AppUser user;
}
