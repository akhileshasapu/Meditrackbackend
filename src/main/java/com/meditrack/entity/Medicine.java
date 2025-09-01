package com.meditrack.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "medicines")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String dosage;

    private String instructions;

    @ElementCollection
    @CollectionTable(name = "medicine_intake_times", joinColumns = @JoinColumn(name = "medicine_id"))
    @Column(name = "intake_time")
    private List<String> intakeTimes;

    private boolean alarmEnabled;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private AppUser user;
}
