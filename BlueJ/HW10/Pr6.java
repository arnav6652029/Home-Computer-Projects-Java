import java.util.*;
class Pr6
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a,b,c,n,d;
        System.out.println("Hello there! Welcome to this program. You will have to enter a number and I will tell you whether it is a Spy number or not.");
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        a = n;
        b = 0;
        d = 1;
        while(a!=0)
        {
            c = a%10;
            b = b+c;
            a = a/10;
            d = d*c;
        }
        System.out.println(n+" was the number and the sum of it's digits is "+b+" and the product of it's digits is "+d+".");
        if (b==d)
        {
            System.out.println(b+" and "+d+" are equal which is why "+n+" is a Spy Number");
        }
        
        else
        {
            System.out.println(b+" and "+d+" are not equal which is why "+n+" is not a Spy Number");
        }
    }
}