import java.util.Scanner;

public class HalfAdder
{
    public static void main(String[] arguments)
    {
        boolean ent1, ent2, result1, result2;
        Scanner scan = new Scanner(System.in);

        ent1 = scan.nextBoolean();
        ent2 = scan.nextBoolean();

        result1 = ent1 && ent2;
        result2 = ent1 ^ ent2;

        System.out.println(""+ result1 +" "+ result2);
        
        scan.close();
    }
}