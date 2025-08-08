package com.k1lucena.gestbem.generic;

import jakarta.annotation.PostConstruct;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.util.Map;

/**
 *
 * @author k1
 */
public abstract class ManagerGeneric implements Serializable{
    
    private String visualizar;
    private String editar;
    
    @PostConstruct
    public void init() {
        carregarParametros();
        
        
    }
    
    
    private void carregarParametros() {
        Map<String, String> params = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap();
        this.visualizar = params.get("visualizar");
        this.editar = params.get("editar");
    }
    
    public boolean isVizualizar() {
        return this.visualizar != null && !this.visualizar.isEmpty();
    }
    
    public boolean isEditar() {
        return this.editar != null && !this.editar.isEmpty();
    }
    
    public boolean isCadastrar() {
        return !this.isVizualizar()&& !this.isEditar();
    }

}
