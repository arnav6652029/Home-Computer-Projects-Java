import java.util.*;
class Pr3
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
        while(a!=0)
        {
            c = a%10;
            b = b+c;
            a = a/10;
        }
        System.out.println(n+" was the number and the sum of it's digits is "+b);
    }
}