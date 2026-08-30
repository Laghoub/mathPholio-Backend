package com.example.demo.service;

import com.example.demo.dto.ParentDTO;
import com.example.demo.entite.Parent;
import com.example.demo.entite.Student;
import com.example.demo.enumération.Role;
import com.example.demo.mapper.ParentMapper;
import com.example.demo.repository.ParentRepository;
import com.example.demo.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ParentService {

    @Autowired
    private ParentRepository parentRepository;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private EmailService emailService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private ParentMapper parentMapper;

    public List<Parent> findAll() {
        return parentRepository.findAll();
    }



        @Transactional
        public Parent save(ParentDTO dto) {
            // 1. Transformation DTO -> Entité via le Mapper
            Parent parent = parentMapper.toEntity(dto);

            // 2. Vérification (Ta logique habituelle)
            if (parent.getMatricule() == null || parent.getPassword() == null) {
                throw new RuntimeException("Le matricule et le mot de passe doivent être générés par le front");
            }

            // 3. Gestion des identifiants (Héritage User)
            parent.setPasswordProvisoire(parent.getPassword());
            parent.setPassword(passwordEncoder.encode(parent.getPassword()));
            parent.setRole(Role.PARENT);

            // 4. Lien avec les élèves (Conversion des IDs en objets Student)
            if (dto.getStudentIds() != null && !dto.getStudentIds().isEmpty()) {
                List<Student> kids = studentRepository.findAllById(dto.getStudentIds());
                parent.setStudents(kids);
            }

            // 5. Sauvegarde
            Parent savedParent = parentRepository.save(parent);

            // 6. Envoi de l'email
            try {
                emailService.sendCredentials(
                        savedParent.getEmail(),
                        "parent",
                        savedParent.getNom(),
                        savedParent.getMatricule(),
                        savedParent.getPasswordProvisoire()
                );
            } catch (Exception e) {
                System.err.println("Erreur Email: " + e.getMessage());
            }

            return savedParent;
        }


    // Suppression
    public void delete(Long id) {
        // Si tu as des relations ManyToMany avec les élèves,
        // JPA gérera la table de jointure si ton mapping est correct.
        parentRepository.deleteById(id);
    }

    // Édition (Update)
    @Transactional
    public Parent update(Long id, ParentDTO dto) {
        Parent existingParent = parentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Parent non trouvé"));

        // Mise à jour des infos de base (User)
        existingParent.setNom(dto.getNom());
        existingParent.setPrenom(dto.getPrenom());
        existingParent.setEmail(dto.getEmail());

        // Mise à jour des infos spécifiques (Parent)
        existingParent.setAdresse(dto.getAdresse());
        existingParent.setTelephone(dto.getTelephone());

        if (dto.getDateNaissance() != null) {
            existingParent.setDateNaissance(LocalDate.parse(dto.getDateNaissance()));
        }

        // Mise à jour des liens avec les enfants
        if (dto.getStudentIds() != null) {
            List<Student> kids = studentRepository.findAllById(dto.getStudentIds());
            existingParent.setStudents(kids);
        }

        // Note : On ne change pas le mot de passe ici par défaut
        // sauf si tu prévois une fonction "Réinitialiser le mot de passe"

        return parentRepository.save(existingParent);
    }
    }

