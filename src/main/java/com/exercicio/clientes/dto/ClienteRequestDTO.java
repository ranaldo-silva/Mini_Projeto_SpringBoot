package com.exercicio.clientes.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ClienteRequestDTO {
    @NotBlank
    private String nome;
    @NotBlank
    private String email;
    @NotNull
    @Min(18)
    private Integer idade;

    public @NotBlank String getNome() {
        return nome;
    }

    public void setNome(@NotBlank String nome) {
        this.nome = nome;
    }

    public @NotBlank String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank String email) {
        this.email = email;
    }

    public @NotNull @Min(18) Integer getIdade() {
        return idade;
    }

    public void setIdade(@NotNull @Min(18) Integer idade) {
        this.idade = idade;
    }
}
