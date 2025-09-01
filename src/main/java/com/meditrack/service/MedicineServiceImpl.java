package com.meditrack.service;

import com.meditrack.entity.AppUser;
import com.meditrack.entity.Medicine;
import com.meditrack.repository.MedicineRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;

    @Override
    public Medicine saveMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    @Override
    public List<Medicine> getMedicinesByUser(AppUser user) {
        return medicineRepository.findByUser(user);
    }

    @Override
    public Medicine getMedicineById(Long id) {
        return medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found with ID: " + id));
    }

    @Override
    public void deleteMedicine(Long id) {
        medicineRepository.deleteById(id);
    }

    @Override
    public Medicine updateMedicine(Long id, Medicine updatedMedicine) {
        Medicine existing = medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found with ID: " + id));

        existing.setName(updatedMedicine.getName());
        existing.setDosage(updatedMedicine.getDosage());
        existing.setInstructions(updatedMedicine.getInstructions());
        existing.setIntakeTimes(updatedMedicine.getIntakeTimes());
        existing.setAlarmEnabled(updatedMedicine.isAlarmEnabled());

        return medicineRepository.save(existing);
    }
}
