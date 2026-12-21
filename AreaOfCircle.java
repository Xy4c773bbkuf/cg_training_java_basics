import java.util.Scanner;

public class AreaOfCircle{
	public static void main (String[] args){
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the radius : ");
		double radius = scanner.nextDouble();
		final double PI = 3.14;
		double area = PI * radius * radius;
		System.out.printf("The area is : %.2f", area);
		scanner.close();
	}
}