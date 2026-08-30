package com.example.demo.entite;

import com.example.demo.enumération.AttendanceStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "teacher_attendance", uniqueConstraints = {
        @UniqueConstraint(
                columnNames = {"teacher_id", "date", "creneau"}
        )
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherAttendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================
    // TEACHER
    // =========================

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    // =========================
    // DATE
    // =========================

    private LocalDate date;

    // =========================
    // CRENEAU
    // =========================

    private String creneau;

    // =========================
    // STATUT
    // =========================

    @Enumerated(EnumType.STRING)
    private AttendanceStatus statut;

    // =========================
    // RETARD
    // =========================

    private Integer retardMinutes;

    // =========================
    // MOTIF ABSENCE
    // =========================

    private String motif;
}