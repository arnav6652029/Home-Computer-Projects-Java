import java.util.*;
class Pr7
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a,b,c,n;
        System.out.println("Hello there! Welcome to this program. You will have to enter a number and I will tell whether it is a Neon number or not.");
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        a = n*n;
        b = 0;
        while(a!=0)
        {
            c = a%10;
            b = b+c;
            a = a/10;
        }
        System.out.println(n+" was the number and the sum of it's square's ("+n*n+") digits is "+b+".");
        if (b==n)
        {
            System.out.println("They are equal, which is why "+n+" is a Neon Number!");
        }
        else
        {
            System.out.println("They are not equal, which is why "+n+" is not a Neon Number!");
        }
    }
}