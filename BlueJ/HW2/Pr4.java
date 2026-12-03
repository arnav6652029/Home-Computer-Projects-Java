import java.util.*;
class Pr4
{
    void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Hello! Welcome to this program!");
        System.out.println("Now, you just have to enter a number below and I will tell you whether it is a four-digit odd number or not.");
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        if (n%2==1 && n<10000 && n>999)
        {
            System.out.println(n+" is a four-digit number which is odd!");
        }
        else
        {
            System.out.println(n+" is not a four-digit number AND odd.");
        }
    }
}