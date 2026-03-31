package in.sp.main;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import in.sp.enties.User;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        User user1= new User();
        user1.setEmail("sagar@gmail.com");
        user1.setId(4);
        user1.setName("sagar");
    Configuration con = new Configuration();
    con.configure("in/sp/config/hibernate.cfg.xml");
      SessionFactory factory = con.buildSessionFactory();
      Session session = factory.openSession();
      Transaction transaction = session.beginTransaction();
      try {
      session.save(user1);
      transaction.commit();
      }
      catch (Exception e){
    	  e.printStackTrace();
    	  
      }
      try {
    	  User user= new User();

    	  System.out.println(user.getId());
    	  System.out.println(user.getName());
    	  System.out.println(user.getEmail());
      }
      
    
    
    
    catch(Exception e) {
    	e.printStackTrace();
    	
    }
      //select operation
    
      try {
    	  User user= session.get(User.class,4L);
if(user!= null) {
    	  System.out.println(user.getId());
    	  System.out.println(user.getName());
    	  System.out.println(user.getEmail());
}
      }
      
    
    
    
    catch(Exception e) {
    	e.printStackTrace();
    	
    }

      
      //update
      try {
    	  User user= new User();
          user.setId(3);
          user.setName("arjit");
    	 session.saveOrUpdate(user);

    	  
    	  transaction.commit();
      }
      
    
    
    
    catch(Exception e) {
    	transaction.rollback();
    	e.printStackTrace();
    	
    }
    
      //delete 
    
      try {
    	  User user= new User();
          user.setId(3);
          user.setName("arjit");
    	 session.delete(user);

    	  
    	  transaction.commit();
      }
      
    
    
    
    catch(Exception e) {
    	transaction.rollback();
    	e.printStackTrace();
    	
    }
    
    
    
    
    }
}
