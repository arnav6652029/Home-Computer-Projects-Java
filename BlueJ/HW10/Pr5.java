import java.util.*;
class Pr5
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a,b,c,n;
        System.out.println("Hello there! Welcome to this program. You will have to enter a number and I will tell you whether it is a Niven number or not");
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        a = n;
        b = 0;
        while(a!=0)
        {
            c = a%10;
            b = b+c;
            a = a/10;
        }
        if (n%b==0)
        {
            System.out.println(n+" was the number and the sum of it's digits is "+b+". It is divisible by the sum of it's digits. Therefore, it is a Niven number!");
        }
        else
        {
            System.out.println(n+" was the number and the sum of it's digits is "+b+". It is not divisible by the sum of it's digits. Therefore, it is not a Niven number!");
        }
    }
}