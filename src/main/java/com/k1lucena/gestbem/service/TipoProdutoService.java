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

    public int quantidadeTipos(TipoProduto tipoProduto) {
        Query query = getEm().createQuery(
                "SELECT COUNT(tp) FROM TipoProduto tp WHERE tp.ativo = true"
        );
        Long resultado = (Long) query.getSingleResult();
        return resultado.intValue();
    }

    public boolean possuiDependencia(TipoProduto tipoProduto) {
        String jpql = "SELECT COUNT(b) "
                + "FROM Bem b "
                + "JOIN b.tipoProduto tp "
                + "WHERE tp.ativo = true "
                + "AND b.ativo = true "
                + "AND LOWER(tp.nome) LIKE LOWER(:nome)";

        Long count = (Long) getEm()
                .createQuery(jpql, Long.class)
                .setParameter("nome", "%" + tipoProduto.getNome() + "%")
                .getSingleResult();

        return count > 0;
    }

    public List<String> tipoMaisUsado(TipoProduto tipoProduto) {
        String jpql = "WITH contagem AS ( "
                + "  SELECT tp.nome, COUNT(b.id) AS quantidade_bens "
                + "  FROM tipo_produto tp "
                + "  INNER JOIN bem b ON b.tipo_produto_id = tp.id "
                + "  WHERE tp.ativo = true AND b.ativo = true "
                + "  GROUP BY tp.nome "
                + ") "
                + "SELECT nome FROM contagem "
                + "WHERE quantidade_bens = (SELECT MAX(quantidade_bens) FROM contagem)";

        return getEm().createNativeQuery(jpql).getResultList();
    }

    public int bensCategorizados(TipoProduto tipoProduto) {
        String jpql = "SELECT COUNT(b) FROM Bem b JOIN b.tipoProduto tp "
                + "WHERE tp.ativo = true AND b.ativo = true";

        Long resultado = (Long) getEm()
                .createQuery(jpql, Long.class)
                .getSingleResult();

        return resultado.intValue();
    }

}
