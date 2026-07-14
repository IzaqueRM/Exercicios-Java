import java.util.Scanner;

public class And
{
    public static void main(String[] arguments)
    {
        boolean ent1, ent2, result;
        Scanner scan = new Scanner(System.in);

        ent1 = scan.nextBoolean();
        ent2 = scan.nextBoolean();

        result = ent1 && ent2;

        System.out.println(result);
        
        scan.close();
    }
}