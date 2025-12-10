package com.kodnest.fourthHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
       Scanner scan = new Scanner(System.in);
       
       //Hibernate steps
       SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
       Session session=factory.openSession();
       Transaction transaction=session.beginTransaction();
       System.out.println("Enter id of a student to update the name and email");
       int id = scan.nextInt();
       Student obj=session.find(Student.class, id);
       if (obj != null) {
    	   System.out.println("Enter new name and new email");
    	   String name = scan.next();
    	   String email= scan.next();
    	   obj.setName(name);
    	   obj.setEmail(email);
    	   session.merge(obj);
    	   System.out.println("Updated succesfully");
       } else {
    	   System.out.println("Student does not found");
       }
       transaction.commit();
       session.close();
       factory.close();
       scan.close();
       
    }
}
