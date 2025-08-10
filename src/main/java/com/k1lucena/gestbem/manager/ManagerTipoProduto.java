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
                Message.messageInfo("Tipo de produto salvo com sucesso!");
            } else {
                tpService.update(tpProduto);
                carregarTipos();
                Message.messageInfo("Altualizado com sucesso!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            Message.messageError("Ops! Erro ao salvar. Tente novamente.");
        }

    }

    public void remover() {
        try {
            if (tpService.possuiDependencia(tpProduto)) {
                Message.messageWarn("O tipo de produto possui dependências e não pode ser removido!");
            } else {
                tpService.remover(tpProduto);
                carregarTipos();
                Message.messageInfo("Tipo de produto removido com sucesso!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            Message.messageError("Ops! Erro ao remover o tipo de produto. Por favor, tente novamente.");
        }
    }

    public void carregarPorId(Long id) {
        this.tpProduto = tpService.find(id);
    }

    public void novoTipo() {
        tpProduto = new TipoProduto();
    }

    public int carregarQuantidade(TipoProduto tipoProduto) {
        return tpService.quantidadeTipos(tipoProduto);
    }

    public String tipoMaisUsado() {
        List<String> tipos = tpService.tipoMaisUsado(tpProduto);

        if (tipos.isEmpty()) {
            return "Nenhum tipo de produto ativo com bens ativos encontrado.";
        }
        
        if (tipos.size() == 1) {
            return tipos.get(0);
        }
        
        return "Tipos mais usados empatados";
    }
    
    public int bensCategorizados(TipoProduto tipoProduto) {
        return tpService.bensCategorizados(tipoProduto);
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

    @Override
    public String getUrlView() {
        return "";
    }

}
