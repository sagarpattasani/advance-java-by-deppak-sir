package in.sp.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import in.sp.bean.Student;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
    String configuration= "in/sp/resources.xml";
    
     ApplicationContext context = new ClassPathXmlApplicationContext(configuration);
     Student std= context.getBean(Student.class);
     std.display();
     
    }
}
