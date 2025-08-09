package com.k1lucena.gestbem.generic;

import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.util.Map;

/**
 *
 * @author k1
 */
public abstract class ManagerGeneric implements Serializable {

    @PostConstruct
    public void init() {
        carregarParametros();
        instanciar();
    }

    public abstract void carregar(String param);

    public abstract void instanciar();

    private void carregarParametros() {
        Map<String, String> params = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
    }

}
