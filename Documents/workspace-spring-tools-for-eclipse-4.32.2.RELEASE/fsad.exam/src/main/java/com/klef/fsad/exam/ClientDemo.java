package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;


public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        // ==============================
        // I. INSERT using persistent object
        // ==============================
        Shipment s1 = new Shipment(101, "Electronics", "2026-05-02", "Shipped", "Chennai");
        Shipment s2 = new Shipment(102, "Clothes", "2026-05-03", "Processing", "Hyderabad");

        session.save(s1);
        session.save(s2);

        System.out.println("Records inserted successfully!");

        // ==============================
        // II. DELETE using HQL + named parameter
        // ==============================
        int deleteId = 102;

        Query query = session.createQuery("delete from Shipment where id = :sid");
        query.setParameter("sid", deleteId);

        int result = query.executeUpdate();

        System.out.println("Deleted rows: " + result);

        tx.commit();
        session.close();
        sf.close();
    }
}