import java.util.Scanner;

public class Not
{
    public static void main(String[] arguments)
    {
        boolean valor, valorN;
        Scanner scan = new Scanner(System.in);

        valor = scan.nextBoolean();

        valorN = !valor;

        System.out.println(valorN);
        
        scan.close();
    }
}