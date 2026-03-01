package revesion;

import java.util.ArrayList;

public class Semester {
	private ArrayList<GPACalculator> Semester;
	
	Semester(){
		this.Semester = new ArrayList<>();
	}
	public void addSemester(GPACalculator GPA) {
		Semester.add(GPA);
	}
	public void removeSemester(int index) {
		Semester.remove(index);
	}
	public void displaySemester() {
		for(int i = 0; i < Semester.size(); i++) {
	        System.out.println("===== SEMESTER " + (i + 1) + " INFORMATION =====");
	        System.out.printf("%-15s %-10s %-5s %n", "NAME", "CREDITS", "GRADE");
	        System.out.println("----------------------------------------------");
	        
	        Semester.get(i).displayInfos(); 
	        System.out.println();
		}
	}
	public void displayReport() {
		for(int i = 0; i < Semester.size(); i++) {
	        System.out.println("===== SEMESTER " + (i + 1) + " INFORMATION =====");
	        System.out.printf("%-15s %-10s %-5s %n", "NAME", "CREDITS", "GRADE");
	        System.out.println("----------------------------------------------");
	        
	        Semester.get(i).displayInfos(); 
	        Semester.get(i).totalGPA();
	        System.out.println();
		}
		
	}
	public void editSemesterAdd( int y, Course c) {
			Semester.get((y-1)).addCourse(c);	
	}
	public void editSemesterRemove( int semesterNumber, int courseIndex) {
		Semester.get((semesterNumber-1)).removeCourse(courseIndex-1);
    }
	public int size() {
		return Semester.size();
	}

	public void semestersGPA() {
		double totalSemestersGPA = 0.0;
		int totalCreditHours = 0;
		for(GPACalculator g: Semester) {
			totalSemestersGPA += g.getTotalGrade();
			totalCreditHours += g.getCreditHours();
		}
		if (totalCreditHours == 0) {
	        System.out.println("No data available.");
	        return;
	    }
		String total = String.format("%.2f", totalSemestersGPA / totalCreditHours);
		System.out.println("YOUR CUMMULATIVE GPA IS " + total);
		
	}
}
