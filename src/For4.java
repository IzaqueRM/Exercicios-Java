import java.util.Scanner;

public class For4 {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);

		int n = sc.nextInt();

		for (int i=0; i<n; i++) 
		{
			double num = sc.nextDouble();
			double num2 = sc.nextDouble();
			if (num2 == 0)
			{
				System.out.println("divisao impossivel");
			}
			else
			{
				double div = num / num2;
				System.out.println(div);
			}
		}
		sc.close();

	}

}
