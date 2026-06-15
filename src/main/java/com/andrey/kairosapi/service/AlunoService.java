package com.andrey.kairosapi.service;

import com.andrey.kairosapi.dto.AlunoRequest;
import com.andrey.kairosapi.dto.MediaResponse;
import com.andrey.kairosapi.entity.Aluno;
import com.andrey.kairosapi.repository.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Realiza a lógica e entrega o retorno
public class AlunoService {

    private final AlunoRepository repository;
    public AlunoService(
            AlunoRepository repository) {

        this.repository = repository;
    }


    public MediaResponse calcularMedia(AlunoRequest aluno) {



        double media = (aluno.nota1() + aluno.nota2()) / 2;
        String situacao =
                media>= 5
                ? "Aprovado"
                : "Reprovado";

        Aluno entidade = new Aluno();

        entidade.setNome(aluno.nome());
        entidade.setNota1(aluno.nota1());
        entidade.setNota2(aluno.nota2());
        entidade.setMedia(media);
        entidade.setSituacao(situacao);

        repository.save(entidade);


        return new MediaResponse(
                aluno.nome(),
                media,
                situacao);
    }

    public List<Aluno> listarAlunos() {
        return repository.findAll();
    }

}
