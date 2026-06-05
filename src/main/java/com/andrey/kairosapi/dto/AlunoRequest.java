package com.andrey.kairosapi.dto;

// DTO para encapsulamento e tratamento dos dados
public class AlunoRequest {

    private String nome;
    private Double nota1;
    private double nota2;


    //Get-Set Nome
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }


    // Get-Set nota1
    public Double getNota1() {
        return nota1;
    }
    public void setNota1(Double nota1) {
        this.nota1 = nota1;
    }


    // Get-Set nota2
    public Double getNota2() {
        return nota2;
    }
    public void setNota2(Double nota2) {
        this.nota2 = nota2;
    }
}
