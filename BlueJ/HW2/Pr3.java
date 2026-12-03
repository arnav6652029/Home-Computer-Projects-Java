import java.util.*;
class Pr3
{
    void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.println("Hello! Welcome to this program!");
        System.out.println("Now, you just have to enter a number below and I will tell you whether it is a two-digit even number or not.");
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        if (n%2==0 && n<100 && n>9)
        {
            System.out.println(n+" is a two-digit number which is even!");
        }
        else
        {
            System.out.println(n+" is not a two-digit number AND even.");
        }
    }
}