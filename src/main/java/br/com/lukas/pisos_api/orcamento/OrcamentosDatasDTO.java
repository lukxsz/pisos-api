package br.com.lukas.pisos_api.orcamento;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record OrcamentosDatasDTO(
     LocalDate dataCriacao,
     LocalDate dataVisita,
     LocalDate dataInicio,
     LocalDate dataFinalizacao
){}
