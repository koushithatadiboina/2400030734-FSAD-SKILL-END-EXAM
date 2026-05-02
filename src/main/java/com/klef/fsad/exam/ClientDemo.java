package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        // INSERT
        session.beginTransaction();

        CustomerAccount c = new CustomerAccount(
                "Ravi",
                "Test Account",
                new Date(),
                "ACTIVE"
        );

        session.save(c);

        session.getTransaction().commit();

        System.out.println("Record Inserted");

        // UPDATE
        session.beginTransaction();

        CustomerAccount obj = session.get(CustomerAccount.class, c.getId());

        if(obj != null)
        {
            obj.setName("Updated Ravi");
            obj.setStatus("INACTIVE");

            session.update(obj);
        }

        session.getTransaction().commit();

        System.out.println("Record Updated");

        session.close();
        sf.close();
    }
}