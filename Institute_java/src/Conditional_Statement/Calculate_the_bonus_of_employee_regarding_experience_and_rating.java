package Conditional_Statement;

public class Calculate_the_bonus_of_employee_regarding_experience_and_rating {
	public  static double getBonus(int exp, int rating, double salary) {
		if(exp>5 && rating>9) {
			return salary*0.50;
		}
		else if((exp>=3 && exp<=5) &&(rating<=9 && rating>=5)) {
			return salary*0.30;
		}
		else if((exp>=1 && exp<3) && (rating>=3 && rating<5)) {
			return salary*0.10;
		}
		else {
			return 0.0;
		}
		
	}

	public static void main(String[] args) {
	System.out.println(getBonus(1,4,50000));
	}

}
