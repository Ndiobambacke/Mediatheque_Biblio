package dao;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaUtil {
    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("biblioPU");

    public static EntityManagerFactory getEmf() {
        return EMF;
    }

    public static void close() {
        EMF.close();
    }
}
