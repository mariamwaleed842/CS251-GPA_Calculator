package revesion;

public class Course {
	static String[] gradeLetters ={"A+","A","A-","B+","B","B-","C+","C","C-","D+","D","D-","F"};
	static double[] gradeValues = {4.0, 3.7, 3.4, 3.2, 3, 2.8, 2.6, 2.4, 2.2, 2.0, 1.5, 1, 0.0};
	private String name;
	private int credit;
	private String grade;
	private double gradeValue;
	
	Course(String name, int credit, String grade){
		this.name = name;
		this.credit = credit;
		this.grade = grade;
	}
	
	public double getGradeValue() {
		for(int j=0; j<13; j++) {
			if(grade.equalsIgnoreCase(gradeLetters[j])) {
				gradeValue = gradeValues[j];
			}
		}
		return gradeValue;
	}
	public int getCredit() {
		return credit;
	}
	public void displayInfo() {
		
		System.out.printf("%-15s %-10d %-5s %n", name, credit, grade);
		
	}
}