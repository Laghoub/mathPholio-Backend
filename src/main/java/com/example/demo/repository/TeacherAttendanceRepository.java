package com.example.demo.repository;

import com.example.demo.entite.TeacherAttendance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TeacherAttendanceRepository extends JpaRepository<TeacherAttendance, Long> {

    List<TeacherAttendance>
    findByTeacherIdAndDateBetween(

            Long teacherId,

            LocalDate dateDebut,

            LocalDate dateFin
    );
}