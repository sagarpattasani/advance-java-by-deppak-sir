package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.sp.bean.Student;
public class Main {

	public static void main(String[] args) {
		
		String x="in/sp/resources/applicationContext.xml";
		
	ApplicationContext context = new ClassPathXmlApplicationContext(x);
Student std= (Student ) context.getBean("stdId");
std.display();
}}
