package com.example.demo.service;

import com.example.demo.dto.SubjectDTO;
import com.example.demo.entite.Subject;
import com.example.demo.mapper.SubjectMapper;
import com.example.demo.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;
    @Autowired
    private SubjectMapper subjectMapper;

    public List<SubjectDTO> findAll(){
        return subjectRepository.findAll().stream()
                .map(subjectMapper :: toDto)
                .collect(Collectors.toList());
    }

    public SubjectDTO save(SubjectDTO dto){
        Subject entity = subjectMapper.toEntity(dto);
        Subject saved = subjectRepository.save(entity);
        return subjectMapper.toDto(saved);
    }

    public SubjectDTO update(Long id , SubjectDTO dto){
        Subject subexsisting = subjectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matiere non trouvée"));
        subexsisting.setNom(dto.getNom());
        return subjectMapper.toDto(subjectRepository.save(subexsisting));
    }

    public void delete (Long id){
        subjectRepository.deleteById(id);
    }


}
