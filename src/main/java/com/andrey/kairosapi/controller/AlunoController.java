package com.andrey.kairosapi.controller;


import com.andrey.kairosapi.dto.AlunoRequest;
import com.andrey.kairosapi.service.AlunoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    @PostMapping("/media")
    public String calcularMedia(
            @RequestBody AlunoRequest aluno) {

        return service.calcularMedia(aluno);
    }
}
