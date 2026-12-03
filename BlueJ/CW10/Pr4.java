import java.util.*;
class Pr4
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a,b,c,n,ma,mi;
        System.out.println("Hello there! Welcome to this program. You will have to enter a number and I will tell you the biggest and smallest digits.");
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        a = n;
        b = 0;
        mi = 9;
        ma = 0;
        while(a!=0)
        {
            c = a%10;
            a = a/10;
            if (c>ma)
            {
                ma = c;
            }
            if (c<mi)
            {
                mi = c;
            }
        }
        System.out.println(n+" was the number and the biggest digit is "+ma+" and the smallest is "+mi);
    }
}