package com.meditrack.service;

import com.meditrack.entity.AppUser;
import com.meditrack.entity.Medicine;

import java.util.List;

public interface MedicineService {
    Medicine saveMedicine(Medicine medicine);
    List<Medicine> getMedicinesByUser(AppUser user);
    Medicine getMedicineById(Long id);
    void deleteMedicine(Long id);
    Medicine updateMedicine(Long id, Medicine medicine);
}
