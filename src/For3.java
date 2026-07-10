import java.util.Locale;
import java.util.Scanner;

public class For3 {

	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		for(int i=0; i<n; i++)
		{
			
			double value = sc.nextDouble();
			double value2 = sc.nextDouble();
			double value3 = sc.nextDouble();
			double averageW = (value*2 + value2*3 + value3*5)/10;
			System.out.printf("%.1f%n", averageW);
			
		}
		
		
		sc.close();
	}

}
