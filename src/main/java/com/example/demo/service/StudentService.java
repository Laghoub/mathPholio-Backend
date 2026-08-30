package com.example.demo.service;

import com.example.demo.entite.Student;
import com.example.demo.enumération.Role;
import com.example.demo.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    // Récupérer tous les élèves
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    // Récupérer par ID
    public Optional<Student> findById(Long id) {
        return studentRepository.findById(id);
    }

    // SAUVEGARDER (Création ou Mise à jour)

    @Transactional
    public Student save(Student student) {

        if (student.getMatricule() == null || student.getPassword() == null) {
            throw new RuntimeException("Le matricule et le mot de passe doivent être générés par le front");
        }

        student.setPasswordProvisoire(student.getPassword());

        // 2. On hache le mot de passe principal pour la sécurité
        String encodedPassword = passwordEncoder.encode(student.getPassword());
        student.setPassword(encodedPassword);

         student.setRole(Role.ELEVE);

        return studentRepository.save(student);
    }

    private String generateShortPassword(int length) {
        // On retire les caractères ambigus comme 0, O, 1, l, I
        String chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    @Transactional
    public Student updateStudent(Long id, Student studentDetails) {
        // 1. On va chercher l'élève existant en base
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Élève non trouvé"));

        // 2. On met à jour les infos classiques
        existingStudent.setNom(studentDetails.getNom());
        existingStudent.setPrenom(studentDetails.getPrenom());
        existingStudent.setClasse(studentDetails.getClasse());
        existingStudent.setDateNaissance(studentDetails.getDateNaissance());

        // 3. LOGIQUE CRUCIALE DU MOT DE PASSE
        // On compare le mot de passe reçu du formulaire Angular
        // avec le mot de passe provisoire (clair) déjà stocké en base.




        return studentRepository.save(existingStudent);
    }

    // SUPPRIMER
    @Transactional
    public void delete(Long id) {
        studentRepository.deleteById(id);
    }

    public List<Student> searchByKeyword(String keyword) {
        // On passe le même mot-clé pour le nom et le prénom
        return studentRepository.findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCase(keyword, keyword);
    }


}