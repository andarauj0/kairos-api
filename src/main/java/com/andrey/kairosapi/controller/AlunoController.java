package com.andrey.kairosapi.controller;


import com.andrey.kairosapi.dto.AlunoRequest;
import com.andrey.kairosapi.dto.MediaResponse;
import com.andrey.kairosapi.service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController //Recebe e devolve requisições, apenas.
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    @PostMapping("/media")
    public ResponseEntity<MediaResponse> calcularMedia(
         @Valid @RequestBody AlunoRequest aluno) { // Converte o json para objeto

        return ResponseEntity.ok(service.calcularMedia(aluno)); // Execa lógica e retorna
    }
    @GetMapping("/datahora") // Endpoint Data/Hora
    public LocalDateTime obterDataHora() {
        return LocalDateTime.now();
    }
}
