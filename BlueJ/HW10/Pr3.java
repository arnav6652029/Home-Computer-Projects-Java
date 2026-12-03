import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a,b,c,n;
        System.out.println("Hello there! Welcome to this program. You will have to enter a number and I will tell whether it is a Perfect Number or not.");
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        a = 1;
        b = 0;
        while(a<n)
        {
            if (n%a==0)
            {
                b=b+a;
            }
            a = a+1;
        }
        if (b==n)
        {
            System.out.println(n+" is a Perfect Number!");
        }
        else
        {
            System.out.println(n+" is not a Perfect Number!");
        }
    }
}