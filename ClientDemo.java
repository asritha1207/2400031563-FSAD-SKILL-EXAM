package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Inventory inv = new Inventory();
        inv.setName("Laptop");
        inv.setDescription("Dell Laptop");
        inv.setDate(new Date());
        inv.setStatus("Available");
        inv.setPrice(55000);
        inv.setQuantity(5);

        session.save(inv);
        System.out.println("Record Inserted Successfully");

        tx.commit();
        session.close();

        Session session2 = HibernateUtil.getSessionFactory().openSession();
        Transaction tx2 = session2.beginTransaction();

        int deleteId = 1;

        Inventory inv2 = session2.get(Inventory.class, deleteId);

        if(inv2 != null)
        {
            session2.delete(inv2);
            System.out.println("Record Deleted Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        tx2.commit();
        session2.close();
    }
}
