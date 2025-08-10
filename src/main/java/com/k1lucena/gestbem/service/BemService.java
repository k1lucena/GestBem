package com.k1lucena.gestbem.service;

import com.k1lucena.gestbem.generic.ServiceGeneric;
import com.k1lucena.gestbem.model.Bem;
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
public class BemService extends ServiceGeneric<Bem> {

    public BemService() {
        super(Bem.class);
    }

    public void remover(Bem bem) {
        bem.setAtivo(Boolean.FALSE);
        this.update(bem);
    }

    public List<Bem> pesquisarBem(Bem bem) {
        boolean buscaEspecifica = Boolean.FALSE;
        String sql = "select tp from TipoProduto tp where tp.ativo = true";

        if (Utils.isNotEmpty((Collection) bem) && Utils.isNotEmpty(bem.getNome())) {
            sql += " and UPPER(tp.nome) like UPPER(:nome)";
            buscaEspecifica = Boolean.TRUE;
        }

        Query query = getEm().createQuery(sql);

        if (buscaEspecifica) {
            query.setParameter("nome", "%" + bem.getNome().trim() + "%");
        }

        return query.getResultList();
    }

    public int quantidadeBens(Bem bem) {
        Query query = getEm().createQuery(
                "SELECT COUNT(b) FROM Bem b WHERE b.ativo = true"
        );
        Long resultado = (Long) query.getSingleResult();
        return resultado.intValue();
    }
    
    public double valorTotal(Bem bem) {
        Query query = getEm().createNativeQuery("select Sum(b.preco)  from bem b where b.ativo = true");
        Object resultado = query.getSingleResult();
        
        if (resultado == null) {
            return 0.0;
        }
        
        return ((Number) resultado).doubleValue();
       
    }

}
