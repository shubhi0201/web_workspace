package com.coforge.training.hibernatedemo;



import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.coforge.training.hibernatedemo.model.Employee;

/**
 * Hibernate Demo Application to save Employee Objects using Hibernate ORM Tool 
 *
 */
public class EmployeeApp 
{
    public static void main( String[] args )
    {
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
    	
    	// Create Employee Object
    	
    	Employee emp = new Employee(106, "David", "doe", 45000, "ece", "D@hibernatre.org");
    	
    	//save() method is a hibernate method to save the entity , used for non- anotated classes
    	//it returns the generated identifier
    	// used without tranactional context
    	session.save(emp); //Save employee to DB
    	tx.commit();
    	System.out.println("Employee Object Saved");
    	session.close();
    	
    	}
}
