import java.util.*;
class Pr4
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a,b,c,n,d,e,f;
        System.out.println("Hello there! Welcome to this program. You will have to enter a number and I will tell whether it is a Paliprime Number or not.");
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        a = 1;
        b = 0;
        while(a<=n)
        {
            if (n%a==0)
            {
                b=b+1;
            }
            a = a+1;
        }
        d = n;
        e = 0;
        while(d!=0)
        {
            f = d%10;
            e = (e*10)+f;
            d = d/10;
        }
        if (b==2 && e==n)
        {
            System.out.println(n+" is a Paliprime Number!");
        }
        else
        {
            System.out.println(n+" is not a Paliprime Number!");
        }
    }
}