import java.util.Scanner;

public class For5 {

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		int n = sc.nextInt();
		
		int mult = 1;
		for (int i=n; i>0; i--)
		{
			mult = mult *i;
		}
		System.out.println(mult);
		
		sc.close();
	}

}
