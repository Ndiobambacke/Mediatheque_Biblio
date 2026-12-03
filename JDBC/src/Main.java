import Entity.Dvd;
import dao.DvdRepository;

public class Main {
    public static void main(String[] args) {
       DvdRepository dvdRepository = new DvdRepository();
       Dvd d =new Dvd("D05", "Ndioba", 2015, "Khady",12);
       dvdRepository.save(d);
    }
}
