package com.klef.fsad.exam.endexam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        session.beginTransaction();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Name:");
        String name = sc.nextLine();
        System.out.println("Enter Description:");
        String desc = sc.nextLine();
        System.out.println("Enter Status:");
        String status = sc.nextLine();
        Hospital h = new Hospital();
        session.save(h);
        session.getTransaction().commit();
        System.out.println("Inserted Successfully. ID = " + h.getId());
        Session session2 = sf.openSession();
        System.out.println("Enter ID to fetch:");
        int id = sc.nextInt();
        Hospital h2 = session2.get(Hospital.class, id);
        if (h2 != null) 
        {
            System.out.println("ID: " + h2.getId());
            System.out.println("Name: " + h2.getName());
            System.out.println("Description: " + h2.getDescription());
            System.out.println("Status: " + h2.getStatus());
        } 
        else 
        {
            System.out.println("Record not found!");
        }

        session2.close();
        sf.close();
    }
}