package com.klef.fsad.exam;



import org.hibernate.*;
import org.hibernate.query.Query;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Session session = HibernateUtil.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        
        session.save(new Booking("Vishnu", "Confirmed"));
        session.save(new Booking("Ravi", "Pending"));

       
        Query<Booking> query = session.createQuery("from Booking", Booking.class);
        List<Booking> list = query.list();

        System.out.println("All Records:");
        for (Booking b : list) {
            System.out.println(b.getId() + " " + b.getName() + " " + b.getStatus());
        }

        tx.commit();
        session.close();
    }
}

