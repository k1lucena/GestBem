package com.k1lucena.gestbem.model;

import com.k1lucena.gestbem.generic.EntityGeneric;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

/**
 *
 * @author k1
 */
@Entity
public class Bem extends EntityGeneric {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @ManyToOne
    @JoinColumn(name = "tipo_produto_id", nullable = false)
    private TipoProduto tipoProduto;

    @Column(nullable = false)
    private double preco;

    @Column(nullable = false, name = "data_compra")
    private LocalDate dataCompra;

    @Column(nullable = false)
    private int vidaUtil;

    private double valorResidual;

    private LocalDate dataCadastro;
    private LocalDate dataAtualizacao;
    private boolean ativo;

    public double getDepreciacao() {
        if (this.vidaUtil <= 0) {
            return 0;
        }
        return (preco - valorResidual) / vidaUtil;
    }

    public double getTempoUso() {
        long diasUsados = ChronoUnit.DAYS.between(this.dataCompra, LocalDate.now());
        if (diasUsados < 0) {
            return 0.0;
        }
        return diasUsados / 365.00;
    }

    public double getValorAtual() {
        double depAcumulada = getDepreciacao() * getTempoUso();
        double valor = this.preco - depAcumulada;
        return valor;
    }

    public double getPorcentagem() {
        double depAcumulada = getDepreciacao() * getTempoUso();
        double valor = this.preco - this.valorResidual;
        if (valor == 0) {
            return 0.00;
        }
        double porcentagem = (depAcumulada / valor) * 100;
        return porcentagem;
    }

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

    public Bem() {
    }

    public Bem(Long id, String nome, TipoProduto tipoProduto, double preco, LocalDate dataCompra, int vidaUtil, double valorResidual, LocalDate dataCadastro, LocalDate dataAtualizacao, boolean ativo) {
        this.id = id;
        this.nome = nome;
        this.tipoProduto = tipoProduto;
        this.preco = preco;
        this.dataCompra = dataCompra;
        this.vidaUtil = vidaUtil;
        this.valorResidual = valorResidual;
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

    public TipoProduto getTipoProduto() {
        return tipoProduto;
    }

    public double getPreco() {
        return preco;
    }

    public LocalDate getDataCompra() {
        return dataCompra;
    }

    public int getVidaUtil() {
        return vidaUtil;
    }

    public double getValorResidual() {
        return valorResidual;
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

    public void setTipoProduto(TipoProduto tipoProduto) {
        this.tipoProduto = tipoProduto;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setDataCompra(LocalDate dataCompra) {
        this.dataCompra = dataCompra;
    }

    public void setVidaUtil(int vidaUtil) {
        this.vidaUtil = vidaUtil;
    }

    public void setValorResidual(double valorResidual) {
        this.valorResidual = valorResidual;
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
        int hash = 7;
        hash = 29 * hash + Objects.hashCode(this.id);
        hash = 29 * hash + Objects.hashCode(this.nome);
        hash = 29 * hash + Objects.hashCode(this.tipoProduto);
        hash = 29 * hash + (int) (Double.doubleToLongBits(this.preco) ^ (Double.doubleToLongBits(this.preco) >>> 32));
        hash = 29 * hash + Objects.hashCode(this.dataCompra);
        hash = 29 * hash + this.vidaUtil;
        hash = 29 * hash + (int) (Double.doubleToLongBits(this.valorResidual) ^ (Double.doubleToLongBits(this.valorResidual) >>> 32));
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
        final Bem other = (Bem) obj;
        if (Double.doubleToLongBits(this.preco) != Double.doubleToLongBits(other.preco)) {
            return false;
        }
        if (this.vidaUtil != other.vidaUtil) {
            return false;
        }
        if (Double.doubleToLongBits(this.valorResidual) != Double.doubleToLongBits(other.valorResidual)) {
            return false;
        }
        if (this.ativo != other.ativo) {
            return false;
        }
        if (!Objects.equals(this.nome, other.nome)) {
            return false;
        }
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        if (!Objects.equals(this.tipoProduto, other.tipoProduto)) {
            return false;
        }
        if (!Objects.equals(this.dataCompra, other.dataCompra)) {
            return false;
        }
        if (!Objects.equals(this.dataCadastro, other.dataCadastro)) {
            return false;
        }
        return Objects.equals(this.dataAtualizacao, other.dataAtualizacao);
    }

    @Override
    public String toString() {
        return "Bem{" + "id=" + id + ", nome=" + nome + ", tipoProduto=" + tipoProduto + ", preco=" + preco + ", dataCompra=" + dataCompra + ", vidaUtil=" + vidaUtil + ", valorResidual=" + valorResidual + ", dataCadastro=" + dataCadastro + ", dataAtualizacao=" + dataAtualizacao + ", ativo=" + ativo + '}';
    }
}
