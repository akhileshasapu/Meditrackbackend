package com.meditrack.repository;

import com.meditrack.entity.Medicine;
import com.meditrack.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {
    List<Medicine> findByUser(AppUser user);
//    List<Medicine> findByUserId(Long userId);
}
