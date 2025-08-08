package com.k1lucena.gestbem.generic;

import jakarta.persistence.*;
import java.util.List;

/**
 *
 * @author k1
 */
public class ServiceGeneric<T> {
    
    private Class<T> entity;
    
    @PersistenceContext
    EntityManager em;
    
    
    public ServiceGeneric(Class<T> entity){
        this.entity = entity;
    }
    
    public void save(T entity) {
        this.em.persist(entity);
    }
    
    public void update(T entity) {
        getEm().merge(entity);
        getEm().flush();
    }
    
    public void delete(T entity) {
        getEm().remove(em);
        getEm().flush();
    }
    
    public T find(Long id) {
        T object = getEm().find(entity, id);
        getEm().refresh(object);
        return object;
    }
    
    public List<T> findAll() {
        return em.createQuery("SELECT e FROM " + entity.getSimpleName() + " e WHERE e.ativo = true")
                .getResultList();
    }

    public EntityManager getEm() {
        return em;
    }

    public void setEm(EntityManager em) {
        this.em = em;
    }

}
