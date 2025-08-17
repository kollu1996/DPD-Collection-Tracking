/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.dpd.collection.tracking.resources.service;

/**
 *
 * @author sreen
 */
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;
import com.mycompany.dpd.collection.tracking.resources.entity.Collection;


@Stateless
public class CollectionService {

    @PersistenceContext(unitName = "myPU")
    private EntityManager em;

    public void addCollection(Collection collection) {
        em.persist(collection);
    }
    
     public Collection getCollectionById(String collectionId) {
        return em.find(Collection.class, collectionId);
    }

    public List<Collection> getAllCollections() {
        TypedQuery<Collection> query = em.createQuery("SELECT c FROM Collection c", Collection.class);
        return query.getResultList();
    }
    
    public void updateCollection(Collection collection) {
    em.merge(collection);
}
}
