import java.util.Scanner;

public class Potenciacao
{
    public static void main(String[] arguments)
    {
        int num1, num2;
        double pot;
        Scanner scan = new Scanner(System.in);

        num1 = scan.nextInt();
        num2 = scan.nextInt();

        pot = Math.pow(num1, num2);

        System.out.printf("%.4f\n", pot);
        
        scan.close();
    }
}