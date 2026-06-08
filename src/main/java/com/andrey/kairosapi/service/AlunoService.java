package com.andrey.kairosapi.service;

import com.andrey.kairosapi.dto.AlunoRequest;
import org.springframework.stereotype.Service;

@Service // Realiza a lógica e entrega o retorno
public class AlunoService {
    public String calcularMedia(AlunoRequest aluno) {


        //Catch valor nulo
        if (aluno.getNota1() == null) {
            return "Favor, inserir valor nota 1";
        }
        if (aluno.getNota2() == null) {
            return "Favor, inserir valor nota 2";
        }

        //Catch valor indevido
        if (aluno.getNota1() > 10 || aluno.getNota1() < 0) {
            return "Favor, inserir valor de nota 1 entre 0 e 10";
        }
        if (aluno.getNota2() > 10 || aluno.getNota2() < 0) {
            return "Favor, inserir valor nota 2 entre 0 e 10";
        }



        //Calculo média
        double media =
                (aluno.getNota1() + aluno.getNota2()) / 2;


        //Aprovado
        if (media > 5) {
            return
                    "Parabéns "
                    + aluno.getNome()
                    + ", você foi aprovado!!";
        }
        //Reprovado
        if (media < 5) {
            return
                    aluno.getNome()
                    + ", você foi reprovado,";
        }

        //Else
        return
                aluno.getNome()
                + ", você não atingiu a nota de corte e foi reprovado.";
    }

}
