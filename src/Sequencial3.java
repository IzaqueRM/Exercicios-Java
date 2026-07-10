import java.util.Locale;
import java.util.Scanner;

public class Sequencial3 
{

	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		double r, area, pi = 3.14159;
	    
	    r = sc.nextDouble();

	    area = pi * Math.pow(r, 2);

	    System.out.printf("A=%.4f%n", area);
		sc.close();
	}
}