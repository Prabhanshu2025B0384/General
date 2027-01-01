package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {

        Shooter hawabaj = new Shooter(51, "Badmash");
        Shooter chipiyana = new Shooter(60, "Piyush Tomar");

        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
//eager fetching,lazy fetching
        session.beginTransaction();
        //session.persist(hawabaj);
        //session.merge(hawabaj);
        //objects with multiple same id should take notes of that
        System.out.println(session.find(Shooter.class, 60).getName());

        session.getTransaction().commit();
        session.close();
        factory.close();
    }
}