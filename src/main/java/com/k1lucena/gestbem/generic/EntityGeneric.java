package com.k1lucena.gestbem.generic;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 *
 * @author k1
 */
@MappedSuperclass
public abstract class EntityGeneric implements Serializable {

    @Column(name = "data_cadastro")
    private LocalDate dataCadastro;
    @Column(name = "data_atualizacao")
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

    public EntityGeneric() {
    }

    public EntityGeneric(LocalDate dataCadastro, LocalDate dataAtualizacao, boolean ativo) {
        this.dataCadastro = dataCadastro;
        this.dataAtualizacao = dataAtualizacao;
        this.ativo = ativo;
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
        int hash = 5;
        hash = 29 * hash + Objects.hashCode(this.dataCadastro);
        hash = 29 * hash + Objects.hashCode(this.dataAtualizacao);
        hash = 29 * hash + (this.ativo ? 1 : 0);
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
        final EntityGeneric other = (EntityGeneric) obj;
        if (this.ativo != other.ativo) {
            return false;
        }
        if (!Objects.equals(this.dataCadastro, other.dataCadastro)) {
            return false;
        }
        return Objects.equals(this.dataAtualizacao, other.dataAtualizacao);
    }
    
    

}
