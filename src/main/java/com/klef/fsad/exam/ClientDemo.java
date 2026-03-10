package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Transport t1 = new Transport(1,"Bus","10-03-2026","Available");
        Transport t2 = new Transport(2,"Train","11-03-2026","Running");

        session.save(t1);
        session.save(t2);

        tx.commit();

        System.out.println("Records Inserted Successfully");

        Query<Transport> q = session.createQuery("from Transport",Transport.class);

        List<Transport> list = q.list();

        System.out.println("Transport Records:");

        for(Transport t : list)
        {
            System.out.println(t.getId()+" "+t.getName()+" "+t.getDate()+" "+t.getStatus());
        }

        session.close();
        sf.close();
    }
}