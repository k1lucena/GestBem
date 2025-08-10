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

    private String view;

    @PostConstruct
    public void init() {
        carregarParametros();
        
        if (isView()) {
            carregar(this.view);
            return;
        }
        
        instanciar();
    }

    public abstract void carregar(String param);

    public abstract void instanciar();
    
    public abstract String getUrlView();

    private void carregarParametros() {
        Map<String, String> params = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
        this.view = params.get("view");
    }

    public boolean isView() {
        return this.view != null && !this.view.isEmpty();
    }
    
}
