import java.util.*;
class Pr5
{
    void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        double a,b,c;
        System.out.println("I am glad to welcome you to this program!");
        System.out.println("Here, You have to input three numbers and I will tell you the greatest one!");
        System.out.println("Please enter your first number below.");
        a = sc.nextDouble();
        System.out.println("Please enter your second number below.");
        b = sc.nextDouble();
        System.out.println("Please enter your third number below.");
        c = sc.nextDouble();
        if (a>=b && a>=c)
        {
            System.out.println(a+" is the greatest number!");
        }
        else if (b>=a && b>=c)
        {
            System.out.println(b+" is the greatest number!");
        }
        else if (c>=a && c>=b)
        {
            System.out.println(c+" is the greatest number!");
        }
    }
}