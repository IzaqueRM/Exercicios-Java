import java.util.Scanner;

public class ArredondaBaixo
{
    public static void main(String[] arguments)
    {
        float numero;
        double arred;
        Scanner scan = new Scanner(System.in);

        numero = scan.nextFloat();
        arred = Math.floor(numero);
        System.out.printf ("%.4f\n", arred);
        
        scan.close();
    }
}