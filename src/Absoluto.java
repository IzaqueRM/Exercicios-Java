import java.util.Scanner;

public class Absoluto
{
    public static void main(String[] arguments)
    {
        long numero;
        Scanner scan = new Scanner(System.in);
        
        numero = scan.nextLong();
        System.out.println (Math.abs (numero));
        
        scan.close();
    }
}