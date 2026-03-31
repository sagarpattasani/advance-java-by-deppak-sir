package in.sp.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
@Configuration
public class SpringConfigFile {
	@Bean
	public DriverManagerDataSource myDataSource() {
		
		
		DriverManagerDataSource datasrc= new DriverManagerDataSource();
		
		datasrc.setDriverClassName("com.mysql.cj.jdbc.Driver");
		datasrc.setUrl("jdbc:mysql://localhost:3306/spring_jdbc_db");
		datasrc.setUsername("root");
		datasrc.setPassword("root123");
		return datasrc;
	}
	@Bean
	public JdbcTemplate MyJdbcTemplate() {
		JdbcTemplate temp = new JdbcTemplate();
		temp.setDataSource(myDataSource());
		return temp;
	}

}
