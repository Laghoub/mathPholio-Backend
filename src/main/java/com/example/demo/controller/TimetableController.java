package com.example.demo.controller;

import com.example.demo.dto.TimetableDTO;
import com.example.demo.service.TimetableService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/timetable")
@RequiredArgsConstructor
@CrossOrigin("*")
public class TimetableController {

    private final TimetableService timetableService;

    // =========================
    // SAVE
    // =========================

    @PostMapping
    public ResponseEntity<Void>
    saveTimetable(
            @RequestBody
            List<TimetableDTO> dtos
    ) {

        timetableService.saveTimetable(dtos);

        return ResponseEntity.ok().build();
    }

    // =========================
    // GET BY CLASS
    // =========================

    @GetMapping("/classe/{classeId}")
    public ResponseEntity<List<TimetableDTO>>
    getByClasse(
            @PathVariable Long classeId
    ) {

        return ResponseEntity.ok(
                timetableService
                        .getByClasse(classeId)
        );
    }
}