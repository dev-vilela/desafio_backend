package com.vaga.backend.alunos.dto;


import com.vaga.backend.alunos.entity.Matricula;
import org.antlr.v4.runtime.misc.NotNull;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.List;

public record AlunoRequest(String nome, String telefone, LocalDate dataNascimento, @NotNull List< MatriculaDTO> matriculas) {
}
