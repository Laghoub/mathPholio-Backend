package com.example.demo.controller;

import com.example.demo.dto.ParentDTO;
import com.example.demo.entite.Parent;
import com.example.demo.service.ParentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/parents")
@CrossOrigin(origins = "http://localhost:4200", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class ParentController {

    @Autowired
    private ParentService parentService;

    /**
     * Crée un parent, génère ses accès et lie les élèves.
     * Déclenche automatiquement l'envoi de l'email.
     */
    @PostMapping
    public ResponseEntity<Parent> createParent(@RequestBody ParentDTO parentDTO) {
        Parent createdParent = parentService.save(parentDTO);
        return new ResponseEntity<>(createdParent, HttpStatus.CREATED);
    }

    /**
     * Liste tous les parents (optionnel, pour ta page de gestion)
     */
    @GetMapping
    public ResponseEntity<List<Parent>> getAllParents() {
        return ResponseEntity.ok(parentService.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Parent> updateParent(@PathVariable Long id, @RequestBody ParentDTO dto) {
        return ResponseEntity.ok(parentService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParent(@PathVariable Long id) {
        parentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
