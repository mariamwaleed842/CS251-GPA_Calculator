package revesion;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		boolean firstWhile = true;
		while(firstWhile) {
		
			System.out.println("== WELCOME TO MARIAM'S GPA CALCULATOR ==");
			System.out.println(" PLEASE CHOOSE A NUMBER FROM THE MENU ;) ");
			System.out.println(" 1.TOTAL GPA");
			System.out.println(" 2.DETAILED GPA");
			System.out.println(" 3.EXIT");
			
	    	Scanner input = new Scanner(System.in);
	    	int choise = input.nextInt();
	    	switch(choise) {
	    	case 1:
	    		GPACalculator GPA = new GPACalculator();
	    		boolean check = true;
	    		while(check) {
	    			System.out.println(" PLEASE CHOOSE A NUMBER FROM THE MENU ;) ");
	    			System.out.println(" 1.ADD COURSES");
	    			System.out.println(" 2.REMOVE COURSE");
	    			System.out.println(" 3.CALCULATE GPA");
	    			System.out.println(" 4.Exit");
	    			int num = input.nextInt();
	    			switch(num) {
	    			case 1:
	    				System.out.println(" HOW MANY COURSES DO YOU WANT TO ADD ?");
	    				int x = input.nextInt();
	    				for(int i=0; i<x; i++) {
	    					String name;
							int credit;
							System.out.print(" Enter Course "+ (i+1) +" Name : ");
							input.nextLine();
							name = input.nextLine();
							System.out.print(" Enter Course "+ (i+1) +" Credit : ");
							credit = input.nextInt();
							String grade = "";
							while (true) {
							    System.out.print(" Enter Course Grade (ex: A+, A, A-, ..., F): ");
							    grade = input.next().toUpperCase(); 
							   
							    boolean isValid = false;
							    for (String g : Course.gradeLetters) {
							        if (grade.equals(g)) {
							            isValid = true;
							            break;
							        }
							    }
							    
							    if (isValid) break;
							    else System.out.println(" >> Error: Invalid Grade. Please use A+, A, A-, B+, B, B-, C+, C, C-, D+, D, D-, or F.");
							}
	    					Course c = new Course(name, credit, grade);
	    					GPA.addCourse(c);
	    					
	    				}
	    				System.out.printf("%-15s %-10s %-5s %n", "NAME", "CREDITS", "GRADE");
	    				System.out.println("----------------------------------------------");
	    				GPA.displayInfos();
	    				
	    				break;
	    			case 2:
	    				while(true) {
	    					System.out.println(" Enter Course Number You want to Remove ");
		    				int y = input.nextInt();
		    				if(y<=GPA.size()&& y>0) {
		    				GPA.removeCourse(--y);
		    				System.out.printf("%-15s %-10s %-5s %n", "NAME", "CREDITS", "GRADE");
		    				System.out.println("----------------------------------------------");
		    				GPA.displayInfos();
		    				}
		    				else {
		    					System.out.println("\n Invalid Course Number, Please Try Again");
		    					continue;
		    				}
		    				break;
	    				}
	    				break;
	    				
	    		
	    			case 3:
	    				System.out.printf("%-15s %-10s %-5s %n", "NAME", "CREDITS", "GRADE");
	    				System.out.println("----------------------------------------------");
	    				GPA.displayInfos();
	    				GPA.totalGPA();
	    				break;
	    				
	    			case 4:
	    				System.out.println("BYE ;) ");
	    				check = false;
	    				break;
	    			default:
	    	    		System.out.println("\n Invalid Choise Please Try Again");
	    			}
	    		}
	    		break;
	    	case 2:
	    		Semester semesters = new Semester();
	    		boolean bool = true;
	    		while(bool) {
	    			System.out.println(" PLEASE CHOOSE A NUMBER FROM THE MENU ;) ");
	    			System.out.println(" 1.ADD SEMESTER");
	    			System.out.println(" 2.REMOVE SEMESTER");
	    			System.out.println(" 3.EDIT SEMESTER");
	    			System.out.println(" 4.CALCULATE TOTAL GPA");
	    			System.out.println(" 5.PRINT A REPORT");
	    			System.out.println(" 6.EXIT");
	    			int n = input.nextInt();
	    			switch(n) {
	    			case 1:
	    				System.out.println(" HOW MANY SEMESTERS DO YOU WANT TO ADD ?");
	    				int y = input.nextInt();
	    				for(int j=0; j<y; j++) {
	    					GPACalculator GPA1 = new GPACalculator();
	    					System.out.println("\n--- Adding Semester " + (j + 1) + " ---");
							System.out.println(" HOW MANY COURSES DO YOU WANT TO ADD ?");
							int x = input.nextInt();
							for(int i=0; i<x; i++) {
								String name;
								int credit;
								System.out.print(" Enter Course "+ (i+1) +" Name : ");
								input.nextLine();
								name = input.nextLine();
								System.out.print(" Enter Course "+ (i+1) +" Credit : ");
								credit = input.nextInt();
								String grade = "";
								while (true) {
								    System.out.print(" Enter Course Grade (ex: A+, A, A-, ..., F): ");
								    grade = input.next().toUpperCase(); 
								   
								    boolean isValid = false;
								    for (String g : Course.gradeLetters) {
								        if (grade.equals(g)) {
								            isValid = true;
								            break;
								        }
								    }
								    
								    if (isValid) break;
								    else System.out.println(" >> Error: Invalid Grade. Please use A+, A, A-, B+, B, B-, C+, C, C-, D+, D, D-, or F.");
								}
								Course c = new Course(name, credit, grade);
								GPA1.addCourse(c);
							}
							semesters.addSemester(GPA1);
	    				}
	    				semesters.displaySemester();
	    				break;
	    			case 2:
	    				while(true) {
	    					System.out.println(" Enter Semester Number You want to Remove ");
		    				int z = input.nextInt();
		    				if(z<=semesters.size()&& z>0) {
		    				semesters.removeSemester(--z);
		    				semesters.displaySemester();
		    				}
		    				else {
		    					System.out.println("\n Invalid Semester Number");
		    					continue;
		    				}
	    					break;
	    				}
	    				break;
	    			case 3:
	    				boolean checkWhile = true;
	    				while(checkWhile) {
	    					System.out.println(" Enter Semester Number You want to edit ");
		    				int semNumber = input.nextInt();
	    					if(semNumber<=semesters.size()&& semNumber>0) {
								System.out.println(" PLEASE CHOOSE A NUMBER FROM THE MENU ;) ");
				    			System.out.println(" 1.ADD COURSES");
				    			System.out.println(" 2.REMOVE COURSE");
				    			System.out.println(" 3.EXIT");
				    			int m = input.nextInt();
								switch(m) {
								case 1:
									System.out.println(" HOW MANY COURSES DO YOU WANT TO ADD ?");
									int x = input.nextInt();
									for(int i=0; i<x; i++) {
										System.out.println("\n--- Adding Course " + (i + 1) + " ---");
										String name;
										int credit;
										System.out.print(" Enter Course "+ (i+1) +" Name : ");
										input.nextLine();
										name = input.nextLine();
										System.out.print(" Enter Course "+ (i+1) +" Credit : ");
										credit = input.nextInt();
										String grade = "";
										while (true) {
										    System.out.print(" Enter Course Grade (ex: A+, A, A-, ..., F): ");
										    grade = input.next().toUpperCase(); 
										   
										    boolean isValid = false;
										    for (String g : Course.gradeLetters) {
										        if (grade.equals(g)) {
										            isValid = true;
										            break;
										        }
										    }
										    
										    if (isValid) break;
										    else System.out.println(" >> Error: Invalid Grade. Please use A+, A, A-, B+, B, B-, C+, C, C-, D+, D, D-, or F.");
										}    
										Course c = new Course(name, credit, grade);
										semesters.editSemesterAdd(semNumber,c);
										System.out.println(" Course Has Been Added Successfully ");
									}
									checkWhile = false;
									break;
								case 2:
				    				System.out.println(" Enter Course Number You want to Remove ");
				    				int index = input.nextInt();
				    				semesters.editSemesterRemove(semNumber,index);
				    				System.out.println(" Course Has Been Removed Successfully ");
				    				checkWhile = false;
									break;
								case 3:
									checkWhile = false;
									break;
								default:
						    		System.out.println("\n Invalid Choise Please Try Again");
								}
		    				}
	    					else {
	    						System.out.println("\n Invalid Semester Number");
	    					}
	    				}
	    				break;
	    			case 4:
	    				semesters.semestersGPA();
	    				break;
	    			case 5:
	    				System.out.println("===== HERE IT'S, YOUR REPORT =====");
	    				System.out.println();
	    				semesters.displayReport();
	    				semesters.semestersGPA();
	    				break;
	    			case 6:
	    				System.out.println("BYE ;) ");
	    				bool = false;
	    				break;
	    			default:
	    	    		System.out.println("\n Invalid Choise Please Try Again");
	    			}
	    	
	    			
	    		}
	    		break;
	    	case 3:
	    		firstWhile = false;
	    		System.out.println("BYE ;) ");
	    		break;
	    	default:
	    		System.out.println("\n Invalid Choise Please Try Again");
	    	
	    	}
		}
    	
	}

}
