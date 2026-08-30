package com.example.demo.controller;

import com.example.demo.dto.ClasseDTO;
import com.example.demo.entite.Classe;
import com.example.demo.service.ClasseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/classes")
@CrossOrigin(origins = "http://localhost:4200", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class ClasseController {

    @Autowired
    private ClasseService classeService;

    @GetMapping
    public ResponseEntity<List<ClasseDTO>> getAllClasses() {
        List<ClasseDTO> classes = classeService.findAll();
        return ResponseEntity.ok(classes);
    }

    @PostMapping
    public ResponseEntity<ClasseDTO> createClasse(@RequestBody ClasseDTO classeDTO) {
        ClasseDTO createdClasse = classeService.save(classeDTO);
        return new ResponseEntity<>(createdClasse, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClasseDTO> updateClasse(@PathVariable Long id, @RequestBody ClasseDTO classeDTO) {
        return ResponseEntity.ok(classeService.update(id, classeDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClasse(@PathVariable Long id) {
        classeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}