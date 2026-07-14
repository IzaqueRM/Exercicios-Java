import java.util.Scanner;

public class DivisaoReal
{
    public static void main(String[] arguments)
    {
        float numero1, numero2, divisao;
        Scanner scan = new Scanner(System.in);
        
        numero1 = scan.nextFloat();
        numero2 = scan.nextFloat();
        
        divisao = numero1 / numero2;
        System.out.printf ("%.4f\n", divisao);
        
        scan.close();
    }
}