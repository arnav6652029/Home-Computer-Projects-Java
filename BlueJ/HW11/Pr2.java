import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Pr2 ob = new Pr2();//object creation
        Scanner sc = new Scanner(System.in);//scanner input creation
        System.out.println("Hello there and welcome to this program. Here we shall test for Armstrongs. You can enter 10 numbers.");
        int ar1[] = new int[10];
        for(int f=0;f<10;f++)
        {
            System.out.println("Please enter your number below.");
            ar1[f] = sc.nextInt();
        }
        System.out.print("All the numbers you had input are ");
        for (int f=0;f<10;f++)
        {
            System.out.print(ar1[f]+", ");
        }
        System.out.println();
        System.out.print("All the armstrongs you had input are ");
        for (int f=0;f<10;f++)
        {
            int r = ob.cube(ar1[f]);
            if (r==ar1[f])
            {
                System.out.print(ar1[f]+", ");
            }
        }
        System.out.println();
        System.out.print("All the non-armstrongs you had input are ");
        for (int f=0;f<10;f++)
        {
            int r = ob.cube(ar1[f]);
            if (r!=ar1[f])
            {
                System.out.print(ar1[f]+", ");
            }
        }
        System.out.println();
    }
    int cube(int x)
    {
        int a = x;
        int b = 0;
        int c = 0;
        while(a!=0)
        {
            b = a%10;
            a = a/10;
            c = c+(b*b*b);
        }
        return c;
    }
}