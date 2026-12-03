import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Pr2 ob = new Pr2();
        System.out.println("Hello there and welcome to this program. ");
        System.out.println("Here we shall tell you either:");
        System.out.println("1. Your number(x) is divisible by 7 or not. However if your letter(y) is s, we shall check if the last digit of x is 7 or not!");
        System.out.println("2. Which is greater(Your number(a) or Your number(b)).However, if your letter(c) is g, we shall tell you which is smaller!");
        System.out.println("Please enter the value of x as per your choice below.");
        int x = sc.nextInt();
        System.out.println("Please enter the value of y as per your choice below.");
        char y = sc.next().charAt(0);
        System.out.println("Please enter the value of a as per your choice below.");
        int a = sc.nextInt();
        System.out.println("Please enter the value of b as per your choice below.");
        int b = sc.nextInt();
        System.out.println("Please enter the value of c as per your choice below.");
        char c = sc.next().charAt(0);
        System.out.println("Do you want to do the first one or second one? if first enter 1 or else enter 2 below.");
        int ch = sc.nextInt();
        if (ch==1)
        {
            ob.calculate(x,y);
        }
        else if(ch==2)
        {
            ob.calculate(a,b,c);
        }
        else
        {
            System.out.println("You have enter a wrong value. Please try again later.");
        }
    }
    void calculate(int x,char y)
    {
        int a = 0;
        if (y!='s')
        {
            a = x%10;
            if (a==7)
            {
                System.out.println(y+" is not s and 7 is the last digit of "+x+"!");
            }
            else
            {
                System.out.println(y+" is not s and 7 is not the last digit of "+x+"!");
            }
        }
        else
        {
            if (x%7==0)
            {
                System.out.println("s is s and "+x+" is divisible by 7!");
            }
            else
            {
                System.out.println(y+" is s and "+x+" is not divisible by 7!");
            }
        }
    }
    void calculate(int a, int b, char c)
    {
        char g = 'g';
        if (c!=g)
        {
            if (a<b)
            {
                System.out.println(a+" is smaller! I am printing smaller because "+c+" is not g!");
            }
            else if (b<a)
            {
                System.out.println(b+" is smaller! I am printing smaller because "+c+" is not g!");
            }
            else
            {
                System.out.println(a+" and "+b+" are equal and "+c+" is not g!");
            }
        }
        else
        {
            if (a<b)
            {
                System.out.println(b+" is greater! I am printing greater because "+c+" is  g!");
            }
            else if (b<a)
            {
                System.out.println(a+" is greater! I am printing greater because "+c+" is  g!");
            }
            else
            {
                System.out.println(a+" and "+b+" are equal and "+c+" is  g!");
            }
        }
    }
}