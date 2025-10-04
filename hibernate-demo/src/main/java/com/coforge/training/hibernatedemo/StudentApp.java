package com.coforge.training.hibernatedemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.coforge.training.hibernatedemo.model.Product;
import com.coforge.training.hibernatedemo.model.Student;



public class StudentApp {

	public static void main(String[] args) {
		
		//configure hibrnate app
    	Configuration cfg = new Configuration().configure("hibernate.cfg.xml");
    	System.out.println("Configuration object Created");
    	
    	// It is factory of session
    	SessionFactory factory = cfg.buildSessionFactory();
    	System.out.println("SessionFactory object Created");
    	
    	//Create Physical Connection with db
    	Session session = factory.openSession();
    	System.out.println("Session object Created");
    	
    	// Create Transction object to handle transaction
    	Transaction tx = session.beginTransaction();
    	System.out.println("Transaction object Created");
    	
    	Student s1 =new Student();
        
        //setting values to student object using setter methods 
        s1.setName(" ram ");
        s1.setBranch("civil");
        s1.setMarks(68);
        session.persist(s1);// persist() is a JPA method to save the entity , used for annotated classes
		//used within tranactional context
        
        System.out.println("Data sucuessfully saved in Database");
        session.close();
        factory.close();
    	
    	
    	
	}
}
