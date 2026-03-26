package com.vaga.backend.alunos.repository;

import com.vaga.backend.alunos.entity.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
}
