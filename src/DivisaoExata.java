import java.util.Scanner;

public class DivisaoExata
{
    public static void main(String[] arguments)
    {
        long x, y, divEx;
        Scanner scan = new Scanner(System.in);
        
        x = scan.nextLong();
        y = scan.nextLong();
        
        divEx = x%y;
        if (divEx==0)
        {
            System.out.println("a divisao de " + x + " por " + y + " eh exata.");
        }
        else
        {
            
        }
        scan.close();
    }
}