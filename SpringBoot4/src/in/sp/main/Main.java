package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.sp.beans.Student;
import in.sp.resources.SpringConfigFile;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context= new AnnotationConfigApplicationContext(SpringConfigFile.class);
		
		
		
//		Student std=(Student)context.getBean("stdId1");
//		std.display();
		
		
	//same output as above comment part  directly class pass 
//	Student std=	context.getBean(Student.class);
//		std.display();
		
//	Student std=(Student)	context.getBean("StdObj");
//	std.display();
		Student std=(Student)	context.getBean("StdObj");
        	std.display();
        	System.out.println("_____________");
        	Student std2=(Student)	context.getBean("StdObj2");
         	std.display();



	
	
	
	
	
	}
	

}
