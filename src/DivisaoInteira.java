import java.util.Scanner;

public class DivisaoInteira
{
    public static void main(String[] arguments)
    {
        byte numero1;
        byte numero2;
        Scanner scan = new Scanner(System.in);
        
        numero1 = scan.nextByte();
        numero2 = scan.nextByte();
        System.out.println (numero1 / numero2);
        
        scan.close();
    }
}