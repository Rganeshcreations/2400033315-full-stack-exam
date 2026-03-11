package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.util.List;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Session session = HibernateUtil.getFactory().openSession();

        Transaction tx = session.beginTransaction();

        // Insert records
        Booking b1 = new Booking(1,"Ganesh","12-03-2026","Confirmed");
        Booking b2 = new Booking(2,"Rahul","15-03-2026","Pending");

        session.save(b1);
        session.save(b2);

        tx.commit();

        // HQL query to view all records
        String hql = "from Booking";

        Query<Booking> query = session.createQuery(hql,Booking.class);

        List<Booking> list = query.list();

        System.out.println("Booking Records");

        for(Booking b : list)
        {
            System.out.println(b);
        }

        session.close();
    }
}