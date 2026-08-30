package com.example.demo.controller;

import com.example.demo.entite.Student;
import com.example.demo.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})public class StudentController {

    private final StudentService studentService;

    @GetMapping
    public List<Student> getAll() {
        return studentService.findAll();
    }

    @PostMapping
    public Student create(@RequestBody Student student) {
        // Spring va mapper automatiquement le JSON vers l'objet Student
        return studentService.save(student);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @RequestBody Student studentDetails) {
        return studentService.findById(id)
                .map(student -> {
                    student.setNom(studentDetails.getNom());
                    student.setPrenom(studentDetails.getPrenom());
                    student.setDateNaissance(studentDetails.getDateNaissance());
                    student.setClasse(studentDetails.getClasse());
                    student.setPasswordProvisoire(studentDetails.getPasswordProvisoire());
                    // On ne touche pas au parent ici, car ce sera fait via le module Parent
                    return ResponseEntity.ok(studentService.save(student));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.ok().build();
    }

    // Dans ton StudentController existant, ajoute ceci :

    @GetMapping("/search")
    public ResponseEntity<List<Student>> searchStudents(@RequestParam String keyword) {
        // On appelle une méthode du repository qui cherche par nom ou prénom
        List<Student> results = studentService.searchByKeyword(keyword);
        return ResponseEntity.ok(results);
    }



}