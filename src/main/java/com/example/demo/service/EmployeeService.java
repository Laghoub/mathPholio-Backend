package com.example.demo.service;

import com.example.demo.dto.EmployeeDTO;
import com.example.demo.entite.Employee;
import com.example.demo.enumération.Role;
import com.example.demo.mapper.EmployeeMapper;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private EmployeeMapper employeeMapper;
    @Autowired
    private  EmailService emailService;
    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Récupère tous les employés de la base de données
     */
    public List<EmployeeDTO> getAll() {
        // Cette méthode ne ramènera QUE les employés, peu importe leur rôle
        // (Surveillant, Chauffeur, etc.) car elle interroge la table 'employees'
        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toDto)
                .collect(Collectors.toList());
    }

    /**
     * Récupère un employé par son ID
     */
    public EmployeeDTO getById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employé non trouvé avec l'id : " + id));
        return employeeMapper.toDto(employee);
    }

    /**
     * Sauvegarde un nouvel employé
     */
    public EmployeeDTO save(EmployeeDTO dto) {
        // Conversion du DTO en Entité via le mapper
        Employee employee = employeeMapper.toEntity(dto);

        // Note: Le matricule et le password sont déjà générés par le Front
        // et présents dans le DTO selon ta demande.
        String encodedPassword = passwordEncoder.encode(employee.getPassword());
        employee.setPassword(encodedPassword);
        Employee savedEmployee = employeeRepository.save(employee);
        // 5. Envoi de l'email avec les identifiants (Matricule + Pass clair)
        try {
            emailService.sendCredentials(
                    savedEmployee.getEmail(),
                    "Employé",
                    savedEmployee.getPrenom(),
                    savedEmployee.getMatricule(),
                    savedEmployee.getPasswordProvisoire()
            );
        } catch (Exception e) {
            // On log l'erreur mais on ne bloque pas la transaction
            System.err.println("Erreur lors de l'envoi de l'email : " + e.getMessage());
        }
        return employeeMapper.toDto(savedEmployee);
    }

    /**
     * Met à jour un employé existant
     */
    public EmployeeDTO update(Long id, EmployeeDTO dto) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employé non trouvé"));

        // Mise à jour des champs (on ne modifie généralement pas le matricule)
        existingEmployee.setNom(dto.getNom());
        existingEmployee.setPrenom(dto.getPrenom());
        existingEmployee.setEmail(dto.getEmail());
        existingEmployee.setTelephone(dto.getTelephone());
        existingEmployee.setPoste(dto.getPoste());
        existingEmployee.setSalaireBase(dto.getSalaireBase());
        existingEmployee.setDateNaissance(dto.getDateNaissance());

        // Si le rôle a changé
        if (dto.getRole() != null) {
            existingEmployee.setRole(Role.valueOf(dto.getRole()));
        }

        // On ne change le password que s'il est fourni et différent des étoiles
        if (dto.getPassword() != null && !dto.getPassword().equals("*****")) {
            existingEmployee.setPassword(dto.getPassword());
            existingEmployee.setPasswordProvisoire(dto.getPasswordProvisoire());
        }

        Employee updatedEmployee = employeeRepository.save(existingEmployee);
        return employeeMapper.toDto(updatedEmployee);
    }

    /**
     * Supprime un employé
     */
    public void delete(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Impossible de supprimer : Employé non trouvé");
        }
        employeeRepository.deleteById(id);
    }
}
