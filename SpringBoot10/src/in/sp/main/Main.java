package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.sp.bean.Student;
import in.sp.resources.SpringConfigureFile;
public class Main {

	public static void main(String[] args) {
	
		
	ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigureFile.class);
Student std= (Student ) context.getBean(Student.class);
std.display();
}}
