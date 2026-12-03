package dao;

import Entity.Dvd;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.List;

public class DvdRepository {

    public void ajouter(Dvd d) {
        EntityManager em = JpaUtil.getEmf().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(d);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    public List<Dvd> lister() {
        EntityManager em = JpaUtil.getEmf().createEntityManager();
        try {
            return em.createQuery("SELECT d FROM Dvd d", Dvd.class).getResultList();
        } finally {
            em.close();
        }
    }
    public Dvd trouver(String code) {
        EntityManager em = JpaUtil.getEmf().createEntityManager();
        try {
            return em.find(Dvd.class, code);
        } finally {
            em.close();
        }
    }
    public Dvd modifier(Dvd d) {
        EntityManager em = JpaUtil.getEmf().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Dvd resultat = em.merge(d);
            tx.commit();
            return resultat;
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    public boolean supprimer(String code) {
        EntityManager em = JpaUtil.getEmf().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Dvd d = em.find(Dvd.class, code);
            if (d != null) {
                em.remove(d);
            }
            tx.commit();
            return d != null;
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
