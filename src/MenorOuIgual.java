import java.util.Scanner;

public class MenorOuIgual
{
    public static void main(String[] arguments)
    {
        long num1, num2;
        boolean menorOuIgual;
        Scanner scan = new Scanner(System.in);

        num1 = scan.nextLong();
        num2 = scan.nextLong();

        menorOuIgual = num1 <= num2;

        System.out.println(menorOuIgual);
        
        scan.close();
    }
}