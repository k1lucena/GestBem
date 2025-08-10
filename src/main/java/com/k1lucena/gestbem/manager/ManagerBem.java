package com.k1lucena.gestbem.manager;

import com.k1lucena.gestbem.generic.ManagerGeneric;
import com.k1lucena.gestbem.model.Bem;
import com.k1lucena.gestbem.model.TipoProduto;
import com.k1lucena.gestbem.service.BemService;
import com.k1lucena.gestbem.service.TipoProdutoService;
import com.k1lucena.gestbem.utils.Message;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.inject.Named;
import jakarta.faces.view.ViewScoped;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author k1
 */
@Named
@ViewScoped
public class ManagerBem extends ManagerGeneric {

    @EJB
    BemService bemService;

    @EJB
    private TipoProdutoService tipoProdutoService;

    private Bem bem;
    private List<Bem> bens;

    private List<TipoProduto> tipoProdutos;
    private TipoProduto tipoProduto;

    @PostConstruct
    @Override
    public void init() {
        super.init();
        carregarBens();
    }

    @Override
    public void carregar(String param) {
        this.bem = bemService.find(Long.valueOf(param));
    }

    @Override
    public void instanciar() {
        this.bem = new Bem();
        this.bens = new ArrayList<>();
    }

    @Override
    public String getUrlView() {
        return "detalhes-bem.xhtml?view=" + this.bem.getId();
    }

    public void carregarBens() {
        bens = bemService.findAll();
    }

    public void save() {
        if (bem.getTipoProduto() == null) {
            Message.messageError("O tipo do produto precisa ser selecionado!");
            return;
        }
        try {
            if (bem.getId() == null) {
                bemService.save(bem);
                instanciar();
                carregarBens();
                Message.messageInfo("Bem salvo com sucesso!");
            } else {
                bemService.update(bem);
                carregarBens();
                Message.messageInfo("Bem atualizado com sucesso!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            Message.messageError("Ops! Erro ao salvar. Tente novamente.");
        }
    }

    public List<TipoProduto> completeTextTipo(String query) {
        String queryLowerCase = query.toLowerCase();
        return tipoProdutoService.findAll().stream()
                .filter(tp -> tp.getNome().toLowerCase().startsWith(queryLowerCase))
                .collect(Collectors.toList());
    }

    public void remover() {
        try {
            bemService.remover(this.bem);
            carregarBens();
            Message.messageInfo("Bem removido com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
            Message.messageError("Erro ao remover o tipo! Por favor, verifique e tente novamente.");
        }
    }

    public void carregarPorId(Long id) {
        this.bem = bemService.find(id);
    }

    public void novoBem() {
        bem = new Bem();
    }

    public void pesquisar() {
        bens = bemService.pesquisarBem(bem);
    }

    public int carregarQuantidade(Bem bem) {
        return bemService.quantidadeBens(bem);
    }

    public double valorTotal(Bem bem) {
        return bemService.valorTotal(bem);
    }

    public Date getDataAtual() {
        return new Date();
    }

    public BemService getBemService() {
        return bemService;
    }

    public TipoProdutoService getTipoProdutoService() {
        return tipoProdutoService;
    }

    public Bem getBem() {
        return bem;
    }

    public List<Bem> getBens() {
        return bens;
    }

    public List<TipoProduto> getTipoProdutos() {
        return tipoProdutos;
    }

    public TipoProduto getTipoProduto() {
        return tipoProduto;
    }

    public void setBemService(BemService bemService) {
        this.bemService = bemService;
    }

    public void setTipoProdutoService(TipoProdutoService tipoProdutoService) {
        this.tipoProdutoService = tipoProdutoService;
    }

    public void setBem(Bem bem) {
        this.bem = bem;
    }

    public void setBens(List<Bem> bens) {
        this.bens = bens;
    }

    public void setTipoProdutos(List<TipoProduto> tipoProdutos) {
        this.tipoProdutos = tipoProdutos;
    }

    public void setTipoProduto(TipoProduto tipoProduto) {
        this.tipoProduto = tipoProduto;
    }

}
