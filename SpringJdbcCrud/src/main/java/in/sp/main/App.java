package in.sp.main;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import in.sp.bean.Student;
import in.sp.mappers.StudentRowMapper;
import in.sp.resources.SpringConfigFile;

public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);
        
        
        JdbcTemplate jdbctemplate = context.getBean(JdbcTemplate.class);
       
       
        
        // insert the data 
//       int std_roll=122;
//        String std_name="sagar";
//        float std_marks=90.3f;
//      
//       String insert_sql_quuery="INSERT INTO student VALUES(?,?,?)";
//    		  
//    		  int count = jdbctemplate.update(insert_sql_quuery,std_roll,std_name,std_marks);
//    		  if(count>0) {
//    			  System.out.println("sucessfully  executed sql data");
//    			  
//    		  }
//    		  else {
//    			  System.out.println(" not sucessfully  executed sql data");
//  }
//   
        
        
        
        
        
        
        // update the data 
       
//        int std_roll=123;
//        String std_name="alok";
//        float std_marks=99.9f;
//      
//       String insert_sql_quuery="INSERT INTO student VALUES(?,?,?)";
//    		  
//    		  int count = jdbctemplate.update(insert_sql_quuery,std_roll,std_name,std_marks);
//    		  if(count>0) {
//    			  System.out.println("sucessfully  executed sql data");
//    			  
//    		  }
//    		  else {
//    			  System.out.println(" not sucessfully  executed sql data");
//  }
//       
        
        
        
        
        
        
        
        
        // delete the data
//        
//        int std_roll=123;
//      
//       String delete_sql_quuery="DELETE FROM student WHERE std_roll=?";
//    		  
//    		  int count = jdbctemplate.update(delete_sql_quuery,std_roll);
//    		  if(count>0) {
//    			  System.out.println("sucessfully  delete sql data");
//    			  
//    		  }
//    		  else {
//    			  System.out.println("not sucessfully  deleted sql data");
//  }
//     
//   
        
        
        
        
        
        //operation one get table details
        
//        String select_sql_query="SELECT * FROM STUDENT";
//       List<Student> stdList = jdbctemplate.query(select_sql_query,new StudentRowMapper());
//        for(Student std:stdList) {
//        	System.out.println("rollno "+std.getRollno());
//        	System.out.println("Name "+std.getName());
//        	System.out.println("marks  "+std.getMarks());
//        }
//       
//        
//  
        //one row details  
        
        int rollno=122;
        String select_sql_query="SELECT * FROM student WHERE std_roll=?";
       
      List<Student> stdList = jdbctemplate.query(select_sql_query,new StudentRowMapper(),rollno);
       for(Student std:stdList) {
       	System.out.println("rollno "+std.getRollno());
       	System.out.println("Name "+std.getName());
       	System.out.println("marks  "+std.getMarks());
       }
         
       
     
     
    }
}
