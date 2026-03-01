package revesion;
import java.util.ArrayList;

public class GPACalculator {
	private ArrayList<Course> courses;
	private double totalGrade ;
	private int totalCreditHours ;
	
	GPACalculator(){
		this.courses = new ArrayList<>();
	}
	public void addCourse(Course course) {
		courses.add(course);
	}
	
	public void removeCourse(int x) {
		courses.remove(x);
	}
	public void totalGPA() {
		double tempGrade = 0;
	    int tempCredits = 0;
	    for(Course c : courses) {
	        tempCredits += c.getCredit();
	        tempGrade += c.getGradeValue() * c.getCredit();
	    }
	    if (tempCredits == 0) return; 
	    System.out.printf("GPA is %.2f%n", (tempGrade / tempCredits));
		
	}
	public double getTotalGrade() {
		totalGrade = 0.0;
		for(Course c :courses) {
			totalGrade += c.getGradeValue() * c.getCredit();
		}
		return totalGrade;
	}
	public int getCreditHours() {
		totalCreditHours = 0;
		for(Course c :courses) {
			totalCreditHours += c.getCredit();
		}
		return totalCreditHours;
	}

	public void displayInfos() {
		for(Course c: courses) {
			c.displayInfo();
		}
	}
	public int size() {
		return courses.size();
	}
}