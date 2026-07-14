import java.util.Scanner;

public class Radiciacao
{
    public static void main(String[] arguments)
    {
        long num1;
        double rad;
        Scanner scan = new Scanner(System.in);

        num1 = scan.nextLong();

        rad = Math.sqrt(num1);

        System.out.printf("%.4f\n", rad);
        
        scan.close();
    }
}