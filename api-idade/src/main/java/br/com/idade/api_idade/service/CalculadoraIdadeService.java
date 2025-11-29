package br.com.idade.api_idade.service;

import java.time.LocalDate;
import java.time.Period;
import org.springframework.stereotype.Service;

import br.com.idade.api_idade.dto.IdadeResponseDTO;

@Service
public class CalculadoraIdadeService {

    public IdadeResponseDTO calcularIdade(String nome, String sobrenome, LocalDate dataNascimento) {
        
        String nomeCompleto = nome;
        if (sobrenome != null && !sobrenome.isBlank()) {
            nomeCompleto = nome + " " + sobrenome;
        }

        LocalDate hoje = LocalDate.now();

        Period periodo = Period.between(dataNascimento, hoje);

        return new IdadeResponseDTO(
            nomeCompleto, 
            periodo.getYears(), 
            periodo.getMonths(), 
            periodo.getDays()
        );
    }
}