import java.util.*;
class Pr6
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a,b,c,n;
        System.out.println("Hello there! Welcome to this program. You will have to enter a number and I will tell you the sum of it's digits.");
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        a = n;
        b = 0;
        int z = n;
        System.out.print("All the digits of the number are ");
        while(a!=0)
        {
            c = a%10;
            a = a/10;
            for (int d=1;d<=c;d++)
            {
                if (d%c==0)
                {
                    b = b+d;
                }
            }
            System.out.print(c+", ");
            b = 0;
        }
        System.out.println("");
        System.out.print("The sum of their factors are ");
        while(z!=0)
        {
            c = z%10;
            z = z/10;
            for (int d=1;d<=c;d++)
            {
                if (c%d==0)
                {
                    b = b+d;
                }
            }
            System.out.print(b+", ");
            b = 0;
        }
        System.out.println("respectively.");
    }
}