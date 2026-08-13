package com.exercicio.clientes.dto;

public class ClienteResponseDTO {
    private Long id;
    private String nome;
    private String email;
    private Integer idade;
    private Boolean ativo;

    public ClienteResponseDTO(Long id, String nome, String email, Integer idade, Boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.idade = idade;
        this.ativo = ativo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
}
