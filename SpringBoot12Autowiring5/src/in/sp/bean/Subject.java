package in.sp.bean;

import java.util.List;

public class Subject {
	
private	List<String> subjects;

	public List<String> getSujects() {
		return subjects;
	}

	public void setSujects(List<String> sujects) {
		this.subjects = sujects;
	}

	@Override
	public String toString() {
		return subjects.toString();
	}

}
