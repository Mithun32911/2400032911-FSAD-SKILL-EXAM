package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
	public static void main(String[] args) 
	 {
	  Configuration cfg = new Configuration();
	  cfg.configure();

	  SessionFactory sf = cfg.buildSessionFactory();
	  Session session = sf.openSession();

	  Transaction tx = session.beginTransaction();

	  Service s = new Service();
	  s.setId(1);
	  s.setName("Car Service");
	  s.setDate("2026-03-10");
	  s.setStatus("Pending");

	  session.save(s);

	  tx.commit();
	  session.close();

	  Session session2 = sf.openSession();
	  Transaction tx2 = session2.beginTransaction();

	  Query q = session2.createQuery(
	  "update Service set name=:n,status=:s where id=:i");

	  q.setParameter("n","Full Car Service");
	  q.setParameter("s","Completed");
	  q.setParameter("i",1);

	  int result = q.executeUpdate();

	  System.out.println("Rows Updated: "+result);

	  tx2.commit();
	  session2.close();

	  sf.close();
	 }

}
