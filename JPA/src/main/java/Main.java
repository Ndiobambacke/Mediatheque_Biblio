import dao.DvdDao;
import dao.DvdDaoJpa;
import dao.JpaUtil;
import Entity.Document;
import Entity.Dvd;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Main {

    private static void enTransaction(Consumer<DvdDao> travail) {
        EntityManager em = JpaUtil.getEmf().createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            travail.accept(new DvdDaoJpa(em));
            tx.commit();
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    public static void main(String[] args) {
        try {
            enTransaction(dao -> {
                dao.save(new Dvd("D01", "Atlantique", 2019, "Maty DIOP", 105));
                dao.save(new Dvd("D02", "Try", 2012, "Alain GOMIS", 130));
            });

            enTransaction(dao -> dao.findById("D01").ifPresent(Dvd::emprunter));

            EntityManager em = JpaUtil.getEmf().createEntityManager();
            try {
                List<Document> documents = new ArrayList<>(new DvdDaoJpa(em).findAll());
                int total = 0;
                for (Document doc : documents) {
                    System.out.println(doc + " | Prix : " + doc.calculerPrix() + " F");
                    total += doc.calculerPrix();
                }
                System.out.println("Total : " + total + " F");
            } finally {
                em.close();
            }
            boolean[] supprime = new boolean[1];
            enTransaction(dao -> supprime[0] = dao.delete("D02"));
            System.out.println(supprime[0] ? "DVD supprime" : "Aucun DVD avec ce code");
        } finally {
            JpaUtil.close();
        }
    }
}
