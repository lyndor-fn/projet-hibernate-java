package sn.lindor.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import sn.lindor.model.Tissus;
import sn.lindor.model.Type;
import sn.lindor.model.Ventes;

public class HibernateUtil {
    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            Configuration configuration = new Configuration().configure();
            configuration.addAnnotatedClass(Type.class);
            configuration.addAnnotatedClass(Tissus.class);
            configuration.addAnnotatedClass(Ventes.class);
            return configuration.buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Initial SessionFactory creation failed: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        getSessionFactory().close();
    }
}
