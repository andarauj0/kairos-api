package com.andrey.kairosapi.repository;

import com.andrey.kairosapi.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository
        extends JpaRepository<Aluno, Long> {
}