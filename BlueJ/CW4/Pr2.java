import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        double t,c;
        c = 0.0;
        System.out.println("Welcome to thos program! Here, we shall tell you the cost of your parking.");
        System.out.println("To know that, you just have to enter theh number of hours you parked your car below.");
        t = sc.nextDouble();
        if (t<=5)
        {
            c = t*20;
        }
        if (t>5 && t<=8)
        {
            c = (5*20)+((t-5)*35);
        }
        if (t>8)
        {
            c = (5*20)+(3*35)+((t-8)*75);
        }
        System.out.println("Well, your sum is adding up to Rs." + c);
    }
}