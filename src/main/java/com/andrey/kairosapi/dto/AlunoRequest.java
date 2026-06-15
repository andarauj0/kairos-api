package com.andrey.kairosapi.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AlunoRequest(

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotNull(message = "Nota 1 é obrigatória")
        @DecimalMin(value = "0.0", message = "Nota 1 deve ser entre 0 e 10")
        @DecimalMax(value = "10.0", message = "Nota 1 deve ser entre 0 e 10")
        Double nota1,

        @NotNull(message = "Nota 2 é obrigatória")
        @DecimalMin(value = "0.0", message = "Nota 2 deve ser entre 0 e 10")
        @DecimalMax(value = "10.0", message = "Nota 2 deve ser entre 0 e 10")
        Double nota2

) {}