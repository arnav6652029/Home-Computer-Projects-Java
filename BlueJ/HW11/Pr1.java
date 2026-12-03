import java.util.*;
class Pr1 
{
    void main(String args[])
    {
        Pr1 ob = new Pr1();//object creation
        Scanner sc = new Scanner(System.in);//scanner input creation
        System.out.println("Hello there and welcome to this program. Here we shall test for Palindromes. You can enter 20 numbers.");
        int ar1[] = new int[20];
        for(int f=0;f<20;f++)
        {
            System.out.println("Please enter your number below.");
            ar1[f] = sc.nextInt();
        }
        System.out.print("All the numbers you had input are ");
        for (int f=0;f<20;f++)
        {
            System.out.print(ar1[f]+", ");
        }
        System.out.println();
        System.out.print("All the palindromes you had input are ");
        for (int f=0;f<20;f++)
        {
            int r = ob.reverse(ar1[f]);
            if (r==ar1[f])
            {
                System.out.print(ar1[f]+", ");
            }
        }
        System.out.println();
        System.out.print("All the non-palindrome you had input are ");
        for (int f=0;f<20;f++)
        {
            int r = ob.reverse(ar1[f]);
            if (r!=ar1[f])
            {
                System.out.print(ar1[f]+", ");
            }
        }
        System.out.println();
    }
    int reverse(int x)
    {
        int a = x;
        int b = 0;
        int c = 0;
        while(a!=0)
        {
            b = a%10;
            a = a/10;
            c = (c*10)+b;
        }
        return c;
    }
}