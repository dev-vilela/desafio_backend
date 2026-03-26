package com.vaga.backend.alunos.mapper;

import com.vaga.backend.alunos.dto.AlunoRequest;
import com.vaga.backend.alunos.dto.AlunoResponse;
import com.vaga.backend.alunos.dto.MatriculaDTO;
import com.vaga.backend.alunos.entity.Aluno;
import com.vaga.backend.alunos.entity.Matricula;
import com.vaga.backend.alunos.repository.AlunoRepository;
import org.springframework.stereotype.Component;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Component
public class AlunoMapper {

    public Aluno toEntity(AlunoRequest request){
        Aluno aluno = new Aluno();
        aluno.setNome(request.nome());
        aluno.setDataNascimento(request.dataNascimento());
        aluno.setTelefone(request.telefone());

        List<Matricula> matriculas = request.matriculas().stream().map(m ->{
            Matricula matricula = new Matricula();
            matricula.setCodigoMatricula(m.getCodigoMatricula());
            matricula.setDataInicio(m.getDataInicio());
            matricula.setNomeCurso(m.getNomeCurso());

            return matricula;
        }).toList();
        aluno.setMatriculas(matriculas);

        return aluno;
    }

    public AlunoResponse toResponse(Aluno aluno){
        List<MatriculaDTO> matriculaDTOS = aluno.getMatriculas().stream().map(m ->
            new MatriculaDTO(m.getCodigoMatricula(), m.getNomeCurso(), m.getDataInicio())).toList();

        return new AlunoResponse(aluno.getId(), aluno.getNome(), aluno.getTelefone(), aluno.getDataNascimento(), matriculaDTOS);
    }

}
