package com.k1lucena.gestbem.service;

import com.k1lucena.gestbem.generic.ServiceGeneric;
import com.k1lucena.gestbem.model.TipoProduto;
import com.k1lucena.gestbem.utils.Utils;
import jakarta.ejb.Stateless;
import jakarta.persistence.Query;
import java.util.Collection;
import java.util.List;

/**
 *
 * @author k1
 */
@Stateless
public class TipoProdutoService extends ServiceGeneric<TipoProduto> {

    public TipoProdutoService() {
        super(TipoProduto.class);
    }

    public void remover(TipoProduto tipoProduto) {
        tipoProduto.setAtivo(Boolean.FALSE);
        this.update(tipoProduto);
    }

    public List<TipoProduto> pesquisarProduto(TipoProduto tipoProduto) {
        boolean buscaEspecifica = Boolean.FALSE;
        String sql = "select tp from TipoProduto tp where tp.ativo = true";

        if (Utils.isNotEmpty((Collection) tipoProduto) && Utils.isNotEmpty(tipoProduto.getNome())) {
            sql += " and UPPER(tp.nome) like UPPER(:nome)";
            buscaEspecifica = Boolean.TRUE;
        }

        Query query = getEm().createQuery(sql);

        if (buscaEspecifica) {
            query.setParameter("nome", "%" + tipoProduto.getNome().trim() + "%");
        }

        return query.getResultList();
    }

}
