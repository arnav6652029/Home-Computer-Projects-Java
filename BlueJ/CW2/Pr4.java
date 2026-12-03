import java.util.*;
class Pr4
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        double c,t,f;
        System.out.println("Hello there and welcome to this program where we will help you to calculate discounts.");
        System.out.println("In this program, we will be giving you a discount of 10% first and then 5%.");
        System.out.println("Please enter the cost of your article below.");
        c = sc.nextInt();
        t = c*0.9;
        System.out.println("The cost of your article after only a 10% discount is Rs." + t);
        f = t*0.95;
        System.out.println("The cost of your article after a 10% discount and a 5% discount after that is Rs." + f);
    }
}