package dao;
import Entity.Dvd;
import interfaces.DocumentDao;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

public class DvdDaoJpa implements DocumentDao<Dvd> {
    private final EntityManager em;

    public DvdDaoJpa(EntityManager em) {
        this.em = em;
    }



    @Override
    public Dvd save(Dvd d) {
            em.getTransaction().begin();
            em.persist(d);
            em.getTransaction().commit();
            return d;
    }

    @Override
    public Optional<Dvd> findById(String code) {
        return Optional.ofNullable(em.find(Dvd.class, code));
    }

    @Override
    public List<Dvd> findAll() {
        return em.createQuery("select d from Dvd d", Dvd.class).getResultList();
    }


    @Override
    public boolean delete(String code) {
        Dvd d = em.find(Dvd.class, code);
        if (d == null) {
            return false;
        }
        em.remove(d);
        return true;
    }
}
