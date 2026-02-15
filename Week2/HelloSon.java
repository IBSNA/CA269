package Week2;
import java.util.Scanner;

public class HelloSon
{
    //HALF COMPLETED, TRY YOURSELF
    public static void main(String [] args)
    {
        Scanner in = new Scanner(System.in);
        System.out.print("Tell me your name: ");
        String name = in.next();        // Note that the Scanner method, next(), reads in a word.
        in.close();
        System.out.println("Hello " + name);
    }
}