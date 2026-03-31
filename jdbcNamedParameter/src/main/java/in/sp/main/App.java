package in.sp.main;

import java.util.HashMap;
import java.util.Map;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import in.sp.resources.SpringConfigFile;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	  ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);
    	  NamedParameterJdbcTemplate np= context.getBean(NamedParameterJdbcTemplate.class);
    	  Map<String, Object> mp = new HashMap<String, Object>();
    	  mp.put("std_roll", 185);
    	  mp.put("std_name", "sagar");
    	  mp.put("std_marks", 91.2);
    	  String sqlQuery= "INSERT INTO student values (:std_roll,:std_name,:std_marks)";
    	 int count = np.update(sqlQuery, mp);
    	 if(count>0) {
    		 System.out.println("sucesfull");
    	 }
    	 else {
    		 System.out.println("not sucesfull");
    		 
    	 }
    }
}
