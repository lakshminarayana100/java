package Conditional_Statement;

public class Grading_of_Student {
	public static void grade(int marks) {
		if(marks<=100 && marks>=90) {
			System.out.println("A");
		}
		else if(marks<90 && marks>=80) {
			System.out.println("B");
		}
		else if(marks<80 && marks>=70) {
			System.out.println("C");
		}
		else if(marks<70 && marks>=60) {
			System.out.println("D");
		}
		else if(marks<60 && marks>=0) {
			System.out.println("fail");
		}
		else {
			System.out.println("Invalid marks");
		}
	}

	public static void main(String[] args) {
		grade(98);
	}

}
