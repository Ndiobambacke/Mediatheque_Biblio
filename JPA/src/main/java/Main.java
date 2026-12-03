import Entity.Dvd;
import dao.DvdDaoJpa;
import dao.JpaUtil;

public class Main {
    public static void main(String[] args) {
        DvdDaoJpa dvdRepository = new DvdDaoJpa(JpaUtil.getEntityManager());
        Dvd d =new Dvd("D05", "Ndioba", 2015, "Khady",12);
        dvdRepository.save(d);
    }
}
