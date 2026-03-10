package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo 
{

 public static void main(String[] args) 
 {

  SessionFactory sf = new Configuration().configure().buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  // Insert Record 1
  Inventory i1 = new Inventory("Laptop","Dell i5 Laptop","2026-03-10","Available");
  session.save(i1);

  // Insert Record 2
  Inventory i2 = new Inventory("Mouse","Logitech Wireless Mouse","2026-03-09","Available");
  session.save(i2);

  // Insert Record 3
  Inventory i3 = new Inventory("Keyboard","Mechanical Keyboard","2026-03-08","In Stock");
  session.save(i3);

  // Insert Record 4
  Inventory i4 = new Inventory("Monitor","Samsung 24 inch Monitor","2026-03-07","Available");
  session.save(i4);

  System.out.println("Inventory Records Inserted Successfully");

  tx.commit();


  // Delete Example
  Transaction tx2 = session.beginTransaction();

  Inventory obj = session.get(Inventory.class, 1);

  if(obj != null)
  {
   session.delete(obj);
   System.out.println("Record Deleted Successfully with ID: 1");
  }

  tx2.commit();

  session.close();
  sf.close();

 }

}