import java.util.*;
class Pr9
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there, welcome to this program. Here we shall check if your number is a special 2 digit number or not.");
        System.out.println("Please enter your number below.");
        int n = sc.nextInt();
        int a = n;
        int b = 0;
        int c = 1;
        int d = 0;
        int f = 0;
        while (a!=0)
        {
            f = a%10;
            b = b+f;
            c = c*f;
            d = d+1;
            a = a/10;
        }
        int e = b+c;
        if (d==2)
        {
            if (e==n)
            {
                System.out.println(n+" is a Special 2-digit Number!");
            }
            else
            {
                System.out.println(n+" is a 2-digit Number, but it is not Special!");
            }
        }
        else
        {
            System.out.println(n+" is not a 2-digit number! You cannot do that!");
        }
    }
}