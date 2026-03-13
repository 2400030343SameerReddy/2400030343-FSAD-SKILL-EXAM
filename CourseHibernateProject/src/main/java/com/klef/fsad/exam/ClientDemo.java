package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Course.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        try {

            Course c = new Course();
            c.setName("Java Programming");
            c.setDescription("Core Java Course");
            c.setDate("2026-03-13");
            c.setStatus("Active");

            session.beginTransaction();
            session.save(c);
            session.getTransaction().commit();

            System.out.println("Record Inserted with ID: " + c.getId());

            Session session2 = factory.openSession();
            session2.beginTransaction();

            Course course = session2.get(Course.class, c.getId());

            System.out.println("Course Details");
            System.out.println("ID: " + course.getId());
            System.out.println("Name: " + course.getName());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Date: " + course.getDate());
            System.out.println("Status: " + course.getStatus());

            session2.getTransaction().commit();

        } finally {
            factory.close();
        }
    }
}