import java.util.Scanner;

public class MaiorOuIgual
{
    public static void main(String[] arguments)
    {
        long num1, num2;
        boolean mI1;
        Scanner scan = new Scanner(System.in);

        num1 = scan.nextLong();
        num2 = scan.nextLong();

        mI1 = num1 >= num2;

        System.out.println(mI1);
        
        scan.close();
    }
}