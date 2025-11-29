package br.com.idade.api_idade.dto;

public record IdadeResponseDTO(
    String nomeCompleto,
    int anos,  
    int meses,
    int dias
) {
}