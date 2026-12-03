import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a,b,c,n;
        System.out.println("Hello there! Welcome to this program. You will have to enter a number and I will tell whether it is a Palindrome or not.");
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        a = n;
        b = 0;
        while(a!=0)
        {
            c = a%10;
            b = (b*10)+c;
            a = a/10;
        }
        if (b==n)
        {
            System.out.println(n+" is a Palindrome!");
        }
        else
        {
            System.out.println(n+" is not a Palindrome!");
        }
    }
}