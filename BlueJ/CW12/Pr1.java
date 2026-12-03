import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Pr1 ob = new Pr1();
        System.out.println("Hello there and welcome to this program. ");
        System.out.println("Here we shall tell you the sum of numbers upto n and product of numbers form a to b!");
        System.out.println("Please enter the value of n as per your choice below.");
        int n = sc.nextInt();
        System.out.println("Please enter the value of a as per your choice below.");
        int a = sc.nextInt();
        System.out.println("Please enter the value of b as per your choice below.");
        int b = sc.nextInt();
        int s = ob.trial(n);
        int p = ob.trial(a,b);
        System.out.println("The sum of the numbers till n("+n+") is "+s);
        System.out.println("And the product of the numbers from a("+a+") to b("+b+") is "+p+"!");
    }
    int trial(int n)
    {
        int s = 0;
        for (int b=1;b<=n;b++)
        {
            s = s+b;
        }
        return s;
    }
    int trial(int a, int b)
    {
        int s = 1;
        for (a=a;a<=b;a++)
        {
            s = s*a;
        }
        return s;
    }
}