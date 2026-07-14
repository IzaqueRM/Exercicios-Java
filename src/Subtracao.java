import java.util.Scanner;

public class Subtracao
{
    public static void main(String[] arguments)
    {
        int num1, num2, sub;
        Scanner scan = new Scanner(System.in);

        num1 = scan.nextInt();
        num2 = scan.nextInt();

        sub = num1-num2;

        System.out.println(sub);
        
        scan.close();
    }
}