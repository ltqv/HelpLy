package dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import utils.JpaUtils;
import java.util.List;
import java.util.Map;

public abstract class AbstractDAO<T> {
    protected Class<T> entityClass;
    
    public AbstractDAO(Class<T> entityClass) {
        this.entityClass = entityClass;
    }
    
    // Create
    public T create(T entity) {
        EntityManager em = JpaUtils.getEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            em.persist(entity);
            trans.commit();
            return entity;
        } catch (Exception e) {
            if (trans.isActive()) {
                trans.rollback();
            }
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }
    
    // Update
    public T update(T entity) {
        EntityManager em = JpaUtils.getEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            entity = em.merge(entity);
            trans.commit();
            return entity;
        } catch (Exception e) {
            if (trans.isActive()) {
                trans.rollback();
            }
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }
    
    // Delete
    public void delete(Object id) {
        EntityManager em = JpaUtils.getEntityManager();
        EntityTransaction trans = em.getTransaction();
        try {
            trans.begin();
            T entity = em.find(entityClass, id);
            if (entity != null) {
                em.remove(entity);
            }
            trans.commit();
        } catch (Exception e) {
            if (trans.isActive()) {
                trans.rollback();
            }
            throw new RuntimeException(e);
        } finally {
            em.close();
        }
    }
    
    // Find by ID
    public T findById(Object id) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            return em.find(entityClass, id);
        } finally {
            em.close();
        }
    }
    
    // Find all
    public List<T> findAll() {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e";
            TypedQuery<T> query = em.createQuery(jpql, entityClass);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    // Find with pagination
    public List<T> findAll(int page, int size) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT e FROM " + entityClass.getSimpleName() + " e";
            TypedQuery<T> query = em.createQuery(jpql, entityClass);
            query.setFirstResult((page - 1) * size);
            query.setMaxResults(size);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    // Count
    public long count() {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            String jpql = "SELECT COUNT(e) FROM " + entityClass.getSimpleName() + " e";
            return em.createQuery(jpql, Long.class).getSingleResult();
        } finally {
            em.close();
        }
    }
    
    // Execute named query
    protected List<T> executeNamedQuery(String namedQuery, Map<String, Object> params) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            TypedQuery<T> query = em.createNamedQuery(namedQuery, entityClass);
            if (params != null) {
                params.forEach(query::setParameter);
            }
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    // Execute JPQL query
    protected List<T> executeQuery(String jpql, Map<String, Object> params) {
        EntityManager em = JpaUtils.getEntityManager();
        try {
            TypedQuery<T> query = em.createQuery(jpql, entityClass);
            if (params != null) {
                params.forEach(query::setParameter);
            }
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}