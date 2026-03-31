package in.sp.resources;
import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import in.sp.bean.Address;
import in.sp.bean.Student;
import in.sp.bean.Subjects;

@Configuration
public class SpringConfigureFile {

	@Bean
	public  Address createobjAdd() {
		Address ad= new Address();
		ad.setCity("bbsr");
		ad.setHouseno(1234);
		ad.setPincode(754009);
		
		return ad;
		
		
	}
	public Subjects createobjsp() {
		
		
		Subjects sb= new Subjects();
		List<String> s= new ArrayList<String>();
		s.add("java");
		s.add("python");
		s.add("c");
		sb.setSubjects(s);
		
	return sb;
	}
	@Bean
	public  Student createobbjStd() {
		Student st= new Student() ;
	
		st.setName("alok");
		st.setRollno(185);
		//st.setAddress(createobjAdd());
		st.setSubject(createobjsp());
		return st;
		
}
}
