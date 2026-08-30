package com.example.demo.service;

import com.example.demo.dto.TarifClasseDTO;
import com.example.demo.dto.TeacherAssignmentDTO;
import com.example.demo.dto.TeacherDTO;
import com.example.demo.entite.Classe;
import com.example.demo.entite.Subject;
import com.example.demo.entite.TarifClasse;
import com.example.demo.entite.Teacher;
import com.example.demo.enumération.RemunerationType;
import com.example.demo.enumération.Role;
import com.example.demo.mapper.TeacherMapper;
import com.example.demo.repository.ClasseRepository;
import com.example.demo.repository.SubjectRepository;
import com.example.demo.repository.TeacherRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeacherService {

    @Autowired
    private final TeacherRepository teacherRepository;

    @Autowired
    private final ClasseRepository classeRepository;

    @Autowired
    private final TeacherMapper teacherMapper;

    @Autowired
    private final SubjectRepository subjectRepository;

    @Autowired
    private final EmailService emailService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // =========================================
    // GET ALL
    // =========================================

    public List<TeacherDTO> findAll() {

        return teacherRepository.findAll()
                .stream()
                .map(teacherMapper::toDto)
                .collect(Collectors.toList());
    }

    // =========================================
    // GET BY ID
    // =========================================

    public TeacherDTO findById(Long id) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Enseignant non trouvé avec l'id : " + id));

        return teacherMapper.toDto(teacher);
    }

    // =========================================
    // CREATE
    // =========================================

    @Transactional
    public TeacherDTO save(TeacherDTO dto) {

        Teacher teacher = teacherMapper.toEntity(dto);

        // =========================
        // SPECIALITE
        // =========================

        Subject subject = subjectRepository.findById(dto.getSpecialiteId())
                .orElseThrow(() ->
                        new RuntimeException("Matière non trouvée"));

        teacher.setSpecialite(subject);

        // =========================
        // PASSWORD
        // =========================

        String rawPassword = dto.getPassword();

        teacher.setRole(Role.ENSEIGNANT);

        teacher.setPasswordProvisoire(rawPassword);

        teacher.setPassword(passwordEncoder.encode(rawPassword));

        // =========================
        // SAVE
        // =========================

        Teacher savedTeacher = teacherRepository.save(teacher);

        // =========================
        // EMAIL
        // =========================

        try {

            emailService.sendCredentials(
                    savedTeacher.getEmail(),
                    "enseignant",
                    savedTeacher.getPrenom(),
                    savedTeacher.getMatricule(),
                    rawPassword
            );

        } catch (Exception e) {

            System.err.println(
                    "Erreur lors de l'envoi de l'email : " + e.getMessage()
            );
        }

        return teacherMapper.toDto(savedTeacher);
    }

    // =========================================
    // UPDATE
    // =========================================

    @Transactional
    public TeacherDTO update(Long id, TeacherDTO dto) {

        Teacher existingTeacher = teacherRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Enseignant non trouvé"));

        // =========================
        // INFOS
        // =========================

        existingTeacher.setNom(dto.getNom());

        existingTeacher.setPrenom(dto.getPrenom());

        existingTeacher.setEmail(dto.getEmail());

        existingTeacher.setTelephone(dto.getTelephone());

        // =========================
        // SPECIALITE
        // =========================

        if (dto.getSpecialiteId() != null) {

            Subject subject = subjectRepository.findById(dto.getSpecialiteId())
                    .orElseThrow(() ->
                            new RuntimeException("Matière non trouvée"));

            existingTeacher.setSpecialite(subject);
        }

        // =========================
        // REMUNERATION
        // =========================

        existingTeacher.setTypeRemuneration(dto.getTypeRemuneration());

        existingTeacher.setSalaireMensuel(dto.getSalaireMensuel());

        Teacher updatedTeacher = teacherRepository.save(existingTeacher);

        return teacherMapper.toDto(updatedTeacher);
    }

    // =========================================
    // ASSIGN CLASSES
    // =========================================

    @Transactional
    public void assignClasses(Long teacherId, List<Long> classeIds) {

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() ->
                        new RuntimeException("Enseignant non trouvé"));

        List<Classe> classes = classeRepository.findAllById(classeIds);

        teacher.setClasses(classes);

        teacherRepository.save(teacher);
    }

    // =========================================
    // SAVE TARIFS
    // =========================================

    @Transactional
    public void saveTarifs(Long teacherId,
                           List<TarifClasseDTO> tarifs) {

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() ->
                        new RuntimeException("Enseignant non trouvé"));

        // Nettoyage anciens tarifs
        teacher.getGrilleTarifaire().clear();
        teacher.setTypeRemuneration(RemunerationType.HORAIRE);

        // PAS DE SALAIRE FIXE
        teacher.setSalaireMensuel(null);

        teacherRepository.save(teacher);
        for (TarifClasseDTO dto : tarifs) {

            Classe classe = classeRepository.findById(dto.getClasseId())
                    .orElseThrow(() ->
                            new RuntimeException("Classe introuvable"));

            TarifClasse tarif = new TarifClasse();

            tarif.setTeacher(teacher);

            tarif.setClasse(classe);

            tarif.setMontantHeure(dto.getMontantHeure());

            teacher.getGrilleTarifaire().add(tarif);
        }

        teacherRepository.save(teacher);
    }

    // =========================================
    // DELETE
    // =========================================

    @Transactional
    public void delete(Long id) {

        if (!teacherRepository.existsById(id)) {

            throw new RuntimeException(
                    "Impossible de supprimer : Enseignant inexistant"
            );
        }

        teacherRepository.deleteById(id);
    }

    @Transactional
    public TeacherDTO updateSalary(Long id, TeacherDTO dto) {

        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enseignant non trouvé"));

        // Type de rémunération
        teacher.setTypeRemuneration(dto.getTypeRemuneration());

        // Montant mensuel
        teacher.setSalaireMensuel(dto.getSalaireMensuel());

        Teacher saved = teacherRepository.save(teacher);

        return teacherMapper.toDto(saved);
    }

    @Transactional
    public List<TeacherAssignmentDTO> getAssignmentsByClasse(Long classeId) {

        List<Teacher> teachers =
                teacherRepository.findTeachersByClasseId(classeId);

        return teachers.stream().map(t -> {

            TeacherAssignmentDTO dto =
                    new TeacherAssignmentDTO();

            dto.setTeacherId(t.getId());

            dto.setTeacherNom(t.getNom());

            dto.setTeacherPrenom(t.getPrenom());

            if (t.getSpecialite() != null) {

                dto.setSubjectId(
                        t.getSpecialite().getId()
                );

                dto.setSubjectNom(
                        t.getSpecialite().getNom()
                );
            }

            return dto;

        }).toList();
    }
}