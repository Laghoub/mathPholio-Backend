package com.example.demo.dto;

import com.example.demo.enumération.RemunerationType;
import lombok.Data;

@Data
public class TarifClasseDTO {

    private Long classeId;

    private String classeLibelle;

    private Double montantHeure;
}