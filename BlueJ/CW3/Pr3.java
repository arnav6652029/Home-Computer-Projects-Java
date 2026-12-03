import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        double a,b,c;
        System.out.println("Hello there and welcome to this program!"); 
        System.out.println("In this porgram, we are going to check for triange and then going to say what type of triange that is.");
        System.out.println("Please enter the first side of your triange below.");
        a = sc.nextDouble();
        System.out.println("Please enter the second side of your triange below.");
        b = sc.nextDouble();
        System.out.println("Please enter the third side of your triange below.");
        c = sc.nextDouble();
        if (a+b>c && a+c>b && b+c>a)
        {
            if (a!=c && c!=b && b!=a)
            {
                System.out.println("Woah! That is definetly a triange. However, as none of the sides are equal, it is Scalene!");
            }
            else if (a==c && c==b && b==a)
            {
                System.out.println("Hmmm, I feel it CAN BE a triangle. I mean, it is Equilateral!");
            }
            else if (a==b || b==c || a ==c)
            {
                System.out.println("That was a tough one. It is a triange, that I know. But is it iscosceles? Hmm, yest it is!");
            }
        }
        else
        {
            System.out.println("Well, you almost tricked me. You cannot have a triange with those sides!");
        }
    }
}