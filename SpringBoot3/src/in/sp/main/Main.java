package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.sp.beans.Student;

public class Main {
	public static void main(String[] args) {
		
		String cofig_Ioc="/in/sp/resources/applicationContext.xml";
		ApplicationContext context= new ClassPathXmlApplicationContext(cofig_Ioc);
		Student std= (Student)context.getBean("stdId");
		std.display();
		System.out.println("________________________");
		Student std2= (Student)context.getBean("stdId2");
		std.display();
	}
	

}
