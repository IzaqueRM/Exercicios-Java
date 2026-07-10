import java.util.Locale;
import java.util.Scanner;

public class Sequencial5
{

	public static void main(String[] args) 
	{
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int num, horasTrab;
	    double valorHora, salario;

	    num = sc.nextInt();
	    horasTrab = sc.nextInt();
	    valorHora = sc.nextDouble();

	    salario = valorHora * horasTrab;

	    System.out.println("NUMBER = " + num);
	    System.out.printf("SALARY = U$ %.2f%n", salario);
		sc.close();
	}
}