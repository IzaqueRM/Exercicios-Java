import java.util.Scanner;

public class For6 {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		for (int i=n; i>0; i--)
		{
			if (n%i == 0)
			{
				int div = n / i;
				System.out.println(div);
			}
		}
		
		sc.close();
	}

}
