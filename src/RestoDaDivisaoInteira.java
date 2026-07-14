import java.util.Scanner;

public class RestoDaDivisaoInteira
{
    public static void main(String[] arguments)
    {
        int num1, num2, res;
        Scanner scan = new Scanner(System.in);

        num1 = scan.nextInt();
        num2 = scan.nextInt();

        res = num1%num2;

        System.out.println(res);
        
        scan.close();
    }
}