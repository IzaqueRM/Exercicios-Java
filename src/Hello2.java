import java.util.Scanner;

public class Hello2
{
    public static void main(String[] arguments)
    {
    	String nome;
        Scanner scan = new Scanner(System.in);
        
        nome = scan.next();
        System.out.println("Hello " + nome + ". Welcome!");
        
        scan.close();
    }
}