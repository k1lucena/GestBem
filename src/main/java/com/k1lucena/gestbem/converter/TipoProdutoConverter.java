package com.k1lucena.gestbem.converter;

import com.k1lucena.gestbem.model.TipoProduto;
import com.k1lucena.gestbem.service.TipoProdutoService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import jakarta.inject.Inject;
import jakarta.inject.Named;

/**
 *
 * @author k1
 */
@Named
@ApplicationScoped
@FacesConverter(value = "tipoProdutoConverter", managed = true)
public class TipoProdutoConverter implements Converter<TipoProduto> {

    @Inject
    private TipoProdutoService tipoProdutoService;

    public TipoProduto getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }

        try {
            Long id = Long.valueOf(value);
            return tipoProdutoService.find(id);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public String getAsString(FacesContext context, UIComponent component, TipoProduto produto) {
        return (produto != null && produto.getId() != null) ? produto.getId().toString() : "";
    }

}
