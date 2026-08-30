package com.example.demo.entite;

import com.example.demo.entite.Classe;
import com.example.demo.entite.Subject;
import com.example.demo.entite.Teacher;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "timetable",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {
                                "classe_id",
                                "jour",
                                "heure_debut"
                        }
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Timetable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================
    // CLASS
    // =========================

    @ManyToOne
    @JoinColumn(name = "classe_id")
    private Classe classe;

    // =========================
    // TEACHER
    // =========================

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    // =========================
    // SUBJECT
    // =========================

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;

    // =========================
    // SCHEDULE
    // =========================

    private String jour;

    @Column(name = "heure_debut")
    private String heureDebut;

    @Column(name = "heure_fin")
    private String heureFin;
}