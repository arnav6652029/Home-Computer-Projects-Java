import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        double d,f;
        f = 0.0;
        System.out.println("Hello there and welcome to this program!");
        System.out.println("Here, we shall tell you the amount of fine you owe the library.");
        System.out.println("For knowing that, you just have to type the number of days you have returned the book late below.");
        d = sc.nextDouble();
        if (d<=5)
        {
            f = d*0.4;
        }
        if (d>5 && d<=10)
        {
            f = d*0.65;
        }
        if (d>10)
        {
            f = d*0.8;
        }
        System.out.println("Well, you owe the library Rs." + f);
    }
}