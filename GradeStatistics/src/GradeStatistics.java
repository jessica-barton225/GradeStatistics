import java.util.Scanner;

public class GradeStatistics {

	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		double sum = 0.0;
		double max = 0.0;
		double min = 100.0;
		double average;
		
		int totalGrades = 10;
		System.out.println("Enter " + totalGrades + " grades");
		
		for (int i = 1; i <= totalGrades; i++) {
			System.out.println("Enter grade #" + i + ":");
			
			if (scnr.hasNextDouble()) {
				double nextGrade = scnr.nextDouble();
				sum += nextGrade;
				
				if (nextGrade > max) {
					max = nextGrade;
				}
				
				if (nextGrade < min) {
					min = nextGrade;
				}
			}
			else {
				String invalidInput = scnr.next();
				System.out.println("Invalid input, please enter a numeric grade:");
				--i;
			}
		}
		
		average = sum / 10.0;
		
		System.out.printf("Average: %.2f%n", average);
		System.out.printf("Maximum: %.2f%n", max);
		System.out.printf("Minimum: %.2f%n", min);
		
	}

}
