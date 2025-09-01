package com.meditrack.controller;

import com.meditrack.dto.MedicineDTO;
import com.meditrack.dto.MedicineRequestDTO;
import com.meditrack.entity.AppUser;
import com.meditrack.entity.Medicine;
import com.meditrack.service.AppUserService;
import com.meditrack.service.MedicineService;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
@Builder
@RestController
@RequestMapping("/api/medicines")
@RequiredArgsConstructor
public class MedicineController {

    private final MedicineService medicineService;
    private final AppUserService appUserService;

    // Add a new medicine for the authenticated user
    @PostMapping
    public ResponseEntity<MedicineDTO> addMedicine(@RequestBody MedicineRequestDTO requestDTO,
                                                   Authentication authentication) {
        String username = authentication.getName();
        AppUser user = appUserService.getUserByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        Medicine medicine = Medicine.builder()
                .name(requestDTO.getName())
                .dosage(requestDTO.getDosage())
                .instructions(requestDTO.getInstructions())
                .intakeTimes(requestDTO.getIntakeTimes())
                .alarmEnabled(requestDTO.isAlarmEnabled())
                .user(user)
                .build();

        Medicine saved = medicineService.saveMedicine(medicine);

        MedicineDTO response = MedicineDTO.builder()
                .id(saved.getId())
                .name(saved.getName())
                .dosage(saved.getDosage())
                .instructions(saved.getInstructions())
                .intakeTimes(saved.getIntakeTimes())
                .alarmEnabled(saved.isAlarmEnabled())
                .build();

        return ResponseEntity.ok(response);
    }

    // Get all medicines for the authenticated user
    @GetMapping
    public ResponseEntity<List<MedicineDTO>> getAllMedicines(Authentication authentication) {
        String username = authentication.getName();
        AppUser user = appUserService.getUserByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));

        List<Medicine> medicines = medicineService.getMedicinesByUser(user);

        List<MedicineDTO> result = medicines.stream().map(med -> MedicineDTO.builder()
                .id(med.getId())
                .name(med.getName())
                .dosage(med.getDosage())
                .instructions(med.getInstructions())
                .intakeTimes(med.getIntakeTimes())
                .alarmEnabled(med.isAlarmEnabled())
                .build()).collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    // Get a specific medicine by ID
    @GetMapping("/{id}")
    public ResponseEntity<MedicineDTO> getMedicineById(@PathVariable Long id) {
        Medicine med = medicineService.getMedicineById(id);

        MedicineDTO dto = MedicineDTO.builder()
                .id(med.getId())
                .name(med.getName())
                .dosage(med.getDosage())
                .instructions(med.getInstructions())
                .intakeTimes(med.getIntakeTimes())
                .alarmEnabled(med.isAlarmEnabled())
                .build();

        return ResponseEntity.ok(dto);
    }

    // Update a medicine by ID
    @PutMapping("/{id}")
    public ResponseEntity<MedicineDTO> updateMedicine(@PathVariable Long id,
                                                      @RequestBody MedicineRequestDTO requestDTO) {
        Medicine updated = Medicine.builder()
                .name(requestDTO.getName())
                .dosage(requestDTO.getDosage())
                .instructions(requestDTO.getInstructions())
                .intakeTimes(requestDTO.getIntakeTimes())
                .alarmEnabled(requestDTO.isAlarmEnabled())
                .build();

        Medicine saved = medicineService.updateMedicine(id, updated);

        MedicineDTO dto = MedicineDTO.builder()
                .id(saved.getId())
                .name(saved.getName())
                .dosage(saved.getDosage())
                .instructions(saved.getInstructions())
                .intakeTimes(saved.getIntakeTimes())
                .alarmEnabled(saved.isAlarmEnabled())
                .build();

        return ResponseEntity.ok(dto);
    }

    // Delete a medicine by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
        return ResponseEntity.noContent().build();
    }
}
