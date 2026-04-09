import java.io.*;
import java.util.Scanner; 
 class temperature
{
public static void main (String args[])
{
double Fahrenheit, celsius;
System.out.println("Enter the temperature in celsius"); 
Scanner s=new Scanner(System.in); 
celsius=s.nextDouble();
Fahrenheit =((celsius*9)/5)+32;
System.out.println("Temperature in Fahrenheit is: "+Fahrenheit);
}
}