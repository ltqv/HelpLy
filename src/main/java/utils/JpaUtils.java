package utils;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JpaUtils {
    private static EntityManagerFactory emf;

    static {
        try {
            emf = Persistence.createEntityManagerFactory("OE_PU");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to initialize JPA", e);
        }
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void shutdown() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }

    // ===== MAIN để test JPA =====
    public static void main(String[] args) {
        System.out.println("Testing JPA connection...");

        EntityManager em = null;
        try {
            em = getEntityManager();
            System.out.println("✅ JPA connected successfully!");
        } catch (Exception e) {
            System.out.println("❌ JPA connection failed!");
            e.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
            shutdown();
        }
    }
}
