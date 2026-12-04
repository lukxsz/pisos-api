package br.com.lukas.pisos_api.orcamento;

import java.time.LocalDate;

public record OrcamentosDatasDTO(
     LocalDate dataVisita,
     LocalDate dataInicio,
     LocalDate dataFinalizacao
){}
