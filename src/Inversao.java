import java.util.Scanner;

public class Inversao
{
    public static void main(String[] args)
    {
        long num, inv;
        Scanner scan = new Scanner(System.in);
        
        num = scan.nextLong();
        inv = -num;
        System.out.println(inv);
        
        scan.close();
    }
}