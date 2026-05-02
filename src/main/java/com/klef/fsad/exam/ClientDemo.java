package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        // 🔹 I. Insert Record using Persistent Object
        Transaction tx1 = session.beginTransaction();

        Shipment s = new Shipment(
                "Electronics Package",
                new Date(),
                "Shipped",
                "Hyderabad",
                "Vijayawada"
        );

        session.save(s);

        tx1.commit();
        System.out.println("Record Inserted Successfully");

        // 🔹 II. Delete using HQL with Named Parameter
        Transaction tx2 = session.beginTransaction();

        int deleteId = s.getId(); // delete inserted record

        String hql = "delete from Shipment where id = :sid";
        Query query = session.createQuery(hql);
        query.setParameter("sid", deleteId);

        int result = query.executeUpdate();

        tx2.commit();

        System.out.println("Rows Deleted: " + result);

        session.close();
        sf.close();
    }
}