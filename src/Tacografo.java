import java.util.Scanner;

public class Tacografo
{
    public static void main(String[] arguments)
    {
        int QdeI, temp, VM, MultTeV, i, soma;

        Scanner scan = new Scanner(System.in);

        QdeI = scan.nextInt();
        i =0;
        soma = 0;
        while(i <QdeI)
        {
            temp = scan.nextInt();
            VM = scan.nextInt();
            MultTeV = temp * VM;
            soma = soma + MultTeV;
            i = i + 1;
        }
        System.out.println(soma);
        
        scan.close();
    }
}