import java.util.Scanner;

public class For2 {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		int sum = 0;
		int sum2 = 0;
		for (int i=0; i<n; i++)
		{
			int x = sc.nextInt();
			if (x >= 10 && x <= 20)
			{
				sum += 1;
			}
			else
			{
				sum2 += 1;
			}
		}
		System.out.println(sum + " in");	
		System.out.println(sum2 + " out");
		sc.close();
	}

}
