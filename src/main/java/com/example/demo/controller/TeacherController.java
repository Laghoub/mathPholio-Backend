package com.example.demo.controller;

import com.example.demo.dto.TarifClasseDTO;
import com.example.demo.dto.TeacherAssignmentDTO;
import com.example.demo.dto.TeacherDTO;
import com.example.demo.service.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    // =========================================
    // GET ALL
    // =========================================

    @GetMapping
    public ResponseEntity<List<TeacherDTO>> getAll() {

        return ResponseEntity.ok(
                teacherService.findAll()
        );
    }

    // =========================================
    // CREATE
    // =========================================

    @PostMapping
    public ResponseEntity<TeacherDTO> create(
            @RequestBody TeacherDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(teacherService.save(dto));
    }

    // =========================================
    // ASSIGN CLASSES
    // =========================================

    @PutMapping("/{id}/classes")
    public ResponseEntity<Void> assignClasses(
            @PathVariable Long id,
            @RequestBody List<Long> classeIds) {

        teacherService.assignClasses(id, classeIds);

        return ResponseEntity.ok().build();
    }

    // =========================================
    // SAVE TARIFS
    // =========================================

    @PutMapping("/{id}/tarifs")
    public ResponseEntity<Void> saveTarifs(
            @PathVariable Long id,
            @RequestBody List<TarifClasseDTO> tarifs) {

        teacherService.saveTarifs(id, tarifs);

        return ResponseEntity.ok().build();
    }

    // =========================================
    // UPDATE
    // =========================================

    @PutMapping("/{id}")
    public ResponseEntity<TeacherDTO> update(
            @PathVariable Long id,
            @RequestBody TeacherDTO dto) {

        return ResponseEntity.ok(
                teacherService.update(id, dto)
        );
    }

    // =========================================
    // DELETE
    // =========================================

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        teacherService.delete(id);

        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/salary")
    public ResponseEntity<TeacherDTO> updateSalary(
            @PathVariable Long id,
            @RequestBody TeacherDTO dto) {

        return ResponseEntity.ok(
                teacherService.updateSalary(id, dto)
        );
    }

    @GetMapping("/classe/{classeId}/assignments")
    public ResponseEntity<List<TeacherAssignmentDTO>>
    getAssignmentsByClasse(
            @PathVariable Long classeId
    ) {

        return ResponseEntity.ok(
                teacherService.getAssignmentsByClasse(classeId)
        );
    }
}