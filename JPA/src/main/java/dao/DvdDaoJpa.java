package dao;
import Entity.Dvd;
import jakarta.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

public class DvdDaoJpa implements DvdDao {
    private final EntityManager em;

    public DvdDaoJpa(EntityManager em) {
        this.em = em;
    }
    @Override
    public Dvd save(Dvd d) {
        if (em.find(Dvd.class, d.getCode()) == null) {
            em.persist(d);
            return d;
        }
        return em.merge(d);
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
