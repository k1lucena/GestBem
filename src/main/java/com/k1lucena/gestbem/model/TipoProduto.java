package com.k1lucena.gestbem.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

/**
 *
 * @author k1
 */
@Entity
public class TipoProduto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private LocalDate dataCadastro;
    private LocalDate dataAtualizacao;
    private boolean ativo;

    @PrePersist
    public void aoCadastrar() {
        this.dataCadastro = LocalDate.now();
        this.dataAtualizacao = LocalDate.now();
        this.ativo = true;
    }

    @PreUpdate
    public void aoAtualizar() {
        this.dataAtualizacao = LocalDate.now();
    }

    public TipoProduto() {
    }

    public TipoProduto(Long id, String nome, LocalDate dataCadastro, LocalDate dataAtualizacao, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.dataCadastro = dataCadastro;
        this.dataAtualizacao = dataAtualizacao;
        this.ativo = ativo;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }

    public LocalDate getDataAtualizacao() {
        return dataAtualizacao;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDataCadastro(LocalDate dataCadastro) {
        this.dataCadastro = dataCadastro;
    }

    public void setDataAtualizacao(LocalDate dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 71 * hash + Objects.hashCode(this.id);
        hash = 71 * hash + Objects.hashCode(this.nome);
        hash = 71 * hash + Objects.hashCode(this.dataCadastro);
        hash = 71 * hash + Objects.hashCode(this.dataAtualizacao);
        hash = 71 * hash + (this.ativo ? 1 : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final TipoProduto other = (TipoProduto) obj;
        if (this.ativo != other.ativo) {
            return false;
        }
        if (!Objects.equals(this.nome, other.nome)) {
            return false;
        }
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        if (!Objects.equals(this.dataCadastro, other.dataCadastro)) {
            return false;
        }
        return Objects.equals(this.dataAtualizacao, other.dataAtualizacao);
    }

    @Override
    public String toString() {
        return "TipoProduto{" + "id=" + id + ", nome=" + nome + ", dataCadastro=" + dataCadastro + ", dataAtualizacao=" + dataAtualizacao + ", ativo=" + ativo + '}';
    }

}
