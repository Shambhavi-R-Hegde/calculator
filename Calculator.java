package calculator;
import java.util.Scanner;

public class Calculator {

	public static void main(String[] args) {
		showMenu();

	}
	private static void showMenu() {
		Scanner sc=new Scanner(System.in);
		int choice;
		do {
			System.out.println("======CALCULATOR MENU======");
			System.out.println("1. Addition\n2. Subtraction\n3. Multiplication\n4. Division\n5. Exit");
			System.out.println("Please Enter the choice of operation you would like to perform: ");
			choice=sc.nextInt();
			
			if(choice>=1&&choice<=4) {
				System.out.println("Enter the first number");
				double a=sc.nextDouble();
				
				System.out.println("Enter the second number");
				double b=sc.nextDouble();
				
				switch(choice) {
				case 1: System.out.println("Result of the addition is: "+sum(a,b));
						break;
				case 2: System.out.println("Result of the subtraction is: "+difference(a,b));
						break;
				case 3: System.out.println("Result of the multiplication is: "+multiply(a,b));
						break;
				case 4: 
					if(b!=0) {
						System.out.println("Result of the division is: "+divide(a,b));
					} else {
						System.out.println("Cannot divide by zero!");
					}
					break;
				}
			}else if(choice==5) {
				System.out.println("Exiting calculator....");
			}else {
				System.out.println("Invalid choice. Please try again!");
			}
			System.out.println();
			
		}while(choice!=5);
		
	}
	public static double sum(double a,double b) {
		return a+b;
	}
	public static double difference(double a,double b) {
		return a-b;
	}
	public static double multiply(double a,double b) {
		return a*b;
	}
	public static double divide(double a,double b) {
		return a/b;
	}

}
