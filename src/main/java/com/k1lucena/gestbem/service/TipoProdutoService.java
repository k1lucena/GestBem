package com.k1lucena.gestbem.service;

import com.k1lucena.gestbem.generic.ServiceGeneric;
import com.k1lucena.gestbem.model.TipoProduto;
import jakarta.ejb.Stateless;
import java.util.List;

/**
 *
 * @author k1
 */
@Stateless
public class TipoProdutoService extends ServiceGeneric<TipoProduto> {

    public TipoProdutoService(Class<TipoProduto> entity) {
        super(entity);
    }

    public void desativar(TipoProduto produto) {
        produto.setAtivo(false);
        this.update(produto);
    }
    
    public List<TipoProduto> pesquisarTipoProduto(TipoProduto tpProduto) {
        boolean buscaEspecifica = Boolean.FALSE;
        String sql = "SELECT tp FROM tipoProduto"
    }
    
}

