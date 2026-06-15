package com.andrey.kairosapi.service;

import com.andrey.kairosapi.dto.AlunoRequest;
import com.andrey.kairosapi.dto.MediaResponse;
import org.springframework.stereotype.Service;

@Service // Realiza a lógica e entrega o retorno
public class AlunoService {
    public MediaResponse calcularMedia(AlunoRequest aluno) {

        double media = (aluno.nota1() + aluno.nota2()) / 2;
        String situacao = media>= 5 ? "Aprovado" : "Reprovado";
        return new MediaResponse(aluno.nome(), media, situacao);



}}
