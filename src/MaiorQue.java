import java.util.Scanner;

public class MaiorQue
{
    public static void main(String[] arguments)
    {
        long num1, num2;
        boolean maior1;
        Scanner scan = new Scanner(System.in);

        num1 = scan.nextLong();
        num2 = scan.nextLong();

        maior1 = num1 > num2;

        System.out.println(maior1);
        
        scan.close();
    }
}