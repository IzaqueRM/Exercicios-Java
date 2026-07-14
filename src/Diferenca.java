import java.util.Scanner;

public class Diferenca
{
    public static void main(String[] arguments)
    {
        long num1, num2;
        boolean dif1;
        Scanner scan = new Scanner(System.in);

        num1 = scan.nextLong();
        num2 = scan.nextLong();

        dif1 = num1 != num2;

        System.out.println(dif1);
        
        scan.close();
    }
}