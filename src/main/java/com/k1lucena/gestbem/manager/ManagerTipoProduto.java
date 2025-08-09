package com.k1lucena.gestbem.manager;

import com.k1lucena.gestbem.generic.ManagerGeneric;
import com.k1lucena.gestbem.model.TipoProduto;
import com.k1lucena.gestbem.service.TipoProdutoService;
import com.k1lucena.gestbem.utils.Message;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author k1
 */
@Named
@ViewScoped
public class ManagerTipoProduto extends ManagerGeneric {

    @EJB
    TipoProdutoService tpService;

    private TipoProduto tpProduto;
    private List<TipoProduto> tpProdutos;

    @PostConstruct
    @Override
    public void init() {
        super.init();
        carregarTipos();
    }

    @Override
    public void carregar(String param) {
        this.tpProduto = tpService.find(Long.valueOf(param));
    }

    @Override
    public void instanciar() {
        this.tpProduto = new TipoProduto();
        this.tpProdutos = new ArrayList<>();
    }

    public void carregarTipos() {
        tpProdutos = tpService.findAll();
    }

    public void save() {
        try {
            if (tpProduto.getId() == null) {
                tpService.save(tpProduto);
                instanciar();
                carregarTipos();
                Message.messageInfo("Salvo com sucesso!");
            } else {
                tpService.update(tpProduto);
                carregarTipos();
                Message.messageInfo("Altualizado com sucesso!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            Message.messageError("Ops, erro ao salvar!");
        }

    }

    public void remover() {
        try {
            tpService.remover(tpProduto);
            carregarTipos();
            Message.messageInfo("Tipo removido com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
            Message.messageError("Ops, erro ao remover o tipo!");
        }
    }

    public void carregarPorId(Long id) {
        this.tpProduto = tpService.find(id);
    }

    public void novoTipo() {
        tpProduto = new TipoProduto();
    }

    public void pesquisar() {
        tpProdutos = tpService.pesquisarProduto(tpProduto);
    }

    public TipoProdutoService getTpService() {
        return tpService;
    }

    public TipoProduto getTpProduto() {
        return tpProduto;
    }

    public List<TipoProduto> getTpProdutos() {
        return tpProdutos;
    }

}
