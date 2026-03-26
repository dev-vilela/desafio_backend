package com.vaga.backend.alunos.dto;


import com.vaga.backend.alunos.entity.Matricula;

import java.time.LocalDate;
import java.util.List;

public record AlunoRequest(String nome, String telefone, LocalDate dataNascimento, List<Matricula> matriculas) {
}
