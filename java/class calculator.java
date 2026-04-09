import java.util.Scanner;
 public class Calculator
{
public static void main(String[] args)
{
double pi = 3.142, area;
Scanner sc = new Scanner(System.in); System.out.print("Enter the radius of the circle: "); double radius = sc.nextDouble();
area = pi * radius * radius;
System.out.printf("The area of the circle with radius %.2f is: %.2f ", radius, area);
}
}