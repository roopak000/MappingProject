package com.tka.july21;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class InsertOperation {

	public static void main(String[] args) {
		
		Configuration config = new Configuration();
		config.configure("hibernate.cfg.xml");
		config.addAnnotatedClass(Student.class);
		config.addAnnotatedClass(Address.class);
		config.addAnnotatedClass(Subject.class);
		SessionFactory factory = config.buildSessionFactory();
		
		//Create a new session
		Session session = factory.openSession();
		
		//Create a transaction
		Transaction tx = session.beginTransaction();
		
		//Create a new student object
		Student student = new Student();
		student.setName("Kishan");
		student.setMarks(90);
		
		//Create a new address object
		Address address = new Address();
		address.setCity("Delhi");
		address.setMob("7777777777");
		
		//Create a new subject object
		Subject subject1 = new Subject();
		subject1.setSname("Java");
		
		//Create a new subject object
		Subject subject2 = new Subject();
		subject2.setSname("Python");
		
		List<Subject> subjects = new ArrayList<>();
		subjects.add(subject1);
		subjects.add(subject2);
		
		//Set the address to the student
		//Unidirectional one-to-one mapping
		student.setAddress(address);
		
		student.setSubjects(subjects);

		//Save the student object
		session.save(student);
		
		
//		Student student = session.get(Student.class, 1);
		
//		session.delete(student);
		
		//Commit the transaction
		tx.commit();
		session.close();
		
	}

}