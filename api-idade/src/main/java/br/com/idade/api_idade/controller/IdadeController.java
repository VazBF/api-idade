package br.com.idade.api_idade.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.idade.api_idade.dto.IdadeResponseDTO;
import br.com.idade.api_idade.service.CalculadoraIdadeService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

@RestController
@RequestMapping("/idade")
@Validated
public class IdadeController {

    @Autowired
    private CalculadoraIdadeService idadeService;

    @GetMapping
    public IdadeResponseDTO calcular(
        
        @RequestParam
        @NotBlank(message = "O nome é obrigatório.")
        String nome,

        @RequestParam(required = false)
        String sobrenome,

        @RequestParam
        @NotNull(message = "A data de nascimento é obrigatória.")
        @Past(message = "A data de nascimento deve estar no passado.")
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) //YYYY-MM-DD
        LocalDate dataNascimento
    ) {
        return idadeService.calcularIdade(nome, sobrenome, dataNascimento);
    }
}