package com.example.demo.service;

import com.example.demo.dto.ClasseDTO;
import com.example.demo.entite.Classe;
import com.example.demo.mapper.ClasseMapper;
import com.example.demo.repository.ClasseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service

public class ClasseService {

    @Autowired
    private ClasseRepository classeRepository;

    @Autowired
    private ClasseMapper classeMapper; // Injection du nouveau Mapper

    public List<ClasseDTO> findAll() {
        return classeRepository.findAll().stream()
                .map(classeMapper::toDTO) // Utilisation du mapper
                .collect(Collectors.toList());
    }

    public ClasseDTO save(ClasseDTO dto) {
        Classe entity = classeMapper.toEntity(dto);
        Classe saved = classeRepository.save(entity);
        return classeMapper.toDTO(saved);
    }

    public ClasseDTO update(Long id, ClasseDTO dto) {
        Classe existing = classeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Classe introuvable"));

        existing.setLibelle(dto.getLibelle());
        existing.setNiveau(dto.getNiveau());
        existing.setTarif(dto.getTarif());

        return classeMapper.toDTO(classeRepository.save(existing));
    }

    public void delete(Long id) {
        classeRepository.deleteById(id);
    }
}