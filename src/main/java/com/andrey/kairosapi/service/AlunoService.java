package com.andrey.kairosapi.service;

import com.andrey.kairosapi.dto.AlunoRequest;
import org.springframework.stereotype.Service;

@Service // Realiza a lógica e entrega o retorno
public class AlunoService {
    public String calcularMedia(AlunoRequest aluno) {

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
