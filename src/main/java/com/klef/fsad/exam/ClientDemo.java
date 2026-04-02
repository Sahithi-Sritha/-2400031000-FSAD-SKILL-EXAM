package com.klef.fsad.exam;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        // Insert Records

        Invoice i1 = new Invoice("Laptop Purchase", new Date(), "PAID", 65000);
        Invoice i2 = new Invoice("Printer Purchase", new Date(), "PENDING", 12000);

        session.save(i1);
        session.save(i2);

        tx.commit();
        session.close();

        // View all records using HQL

        Session session2 = HibernateUtil.getSessionFactory().openSession();

        Query<Invoice> query = session2.createQuery("from Invoice", Invoice.class);

        List<Invoice> list = query.list();

        System.out.println("Invoice Records:");

        for(Invoice inv : list)
        {
            System.out.println(
                    inv.getId()+" "
                    +inv.getName()+" "
                    +inv.getDate()+" "
                    +inv.getStatus()+" "
                    +inv.getAmount());
        }

        session2.close();
    }
}