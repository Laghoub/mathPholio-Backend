package com.example.demo.controller;

import com.example.demo.dto.TeacherAttendanceDTO;
import com.example.demo.dto.TeacherAttendanceTeacherDTO;
import com.example.demo.service.TeacherAttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/teacher-attendance")
@RequiredArgsConstructor
@CrossOrigin("*")
public class TeacherAttendanceController {

    private final TeacherAttendanceService attendanceService;

    // =========================
    // SAVE
    // =========================

    @PostMapping
    public ResponseEntity<Void> saveAttendances(
            @RequestBody List<TeacherAttendanceDTO> dtos) {

        attendanceService.saveAttendances(dtos);

        return ResponseEntity.ok().build();
    }

    // =========================
    // GET ALL
    // =========================

    @GetMapping
    public ResponseEntity<List<TeacherAttendanceDTO>> getAll() {

        return ResponseEntity.ok(attendanceService.findAll());
    }

    @GetMapping("/teachers")
    public ResponseEntity<
            List<TeacherAttendanceTeacherDTO>
            > getTeachersForAttendance(

            @RequestParam String jour,

            @RequestParam String creneau
    ) {

        return ResponseEntity.ok(
                attendanceService
                        .getTeachersForAttendance(
                                jour,
                                creneau
                        )
        );
    }


    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<List<TeacherAttendanceDTO>>
    getByTeacherAndPeriod(

            @PathVariable Long teacherId,

            @RequestParam String dateDebut,

            @RequestParam String dateFin
    ) {

        return ResponseEntity.ok(

                attendanceService
                        .getByTeacherAndPeriod(

                                teacherId,

                                LocalDate.parse(dateDebut),

                                LocalDate.parse(dateFin)
                        )
        );
    }
}