import java.util.Scanner;

public class Eco
{
    public static void main(String[] arguments)
    {
        long numero;
        Scanner scan = new Scanner(System.in);
        
        numero = scan.nextLong();
        System.out.println(numero);
        
        scan.close();
    }
}