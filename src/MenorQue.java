import java.util.Scanner;

public class MenorQue
{
    public static void main(String[] arguments)
    {
        long num1, num2;
        boolean menor1;
        Scanner scan = new Scanner(System.in);

        num1 = scan.nextLong();
        num2 = scan.nextLong();

        menor1 = num1 < num2;

        System.out.println(menor1);
        
        scan.close();
    }
}