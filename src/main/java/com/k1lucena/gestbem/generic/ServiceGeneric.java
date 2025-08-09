package com.k1lucena.gestbem.generic;

import jakarta.persistence.*;
import java.util.List;

/**
 *
 * @author k1
 * @param <T>
 */
public class ServiceGeneric<T> {
    
    private final Class<T> entity;

    @PersistenceContext
    EntityManager em;

    public ServiceGeneric(Class<T> entity) {
        this.entity = entity;
    }

    public void save(T entity) {
        em.persist(entity);
    }

    public void update(T entity) {
        getEm().merge(entity);
        getEm().flush();
    }

    public T find(Long entityID) {
        T objeto = getEm().find(entity, entityID);
        getEm().refresh(objeto);
        return objeto;
    }

    public List<T> findAll() {
        return em
                .createQuery("SELECT e FROM " + entity.getSimpleName() + " e WHERE e.ativo = true")
                .getResultList();
    }

    public EntityManager getEm() {
        return em;
    }

    public void setEm(EntityManager entityManager) {
        this.em = entityManager;
    }

    public Class<T> getEntity() {
        return entity;
    }
    
    
    
    


}
