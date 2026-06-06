package sn.lindor;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import sn.lindor.util.HibernateUtil;

public class Main {
    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            System.out.println("Hibernate est configuré et la session est ouverte.");
            System.out.println("tablescréées.");
            session.getTransaction().commit();
        }
        HibernateUtil.shutdown();
    } 
}
