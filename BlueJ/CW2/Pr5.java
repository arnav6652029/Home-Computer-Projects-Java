import java.util.*;
class Pr5
{
    void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        double d,s,t;
        System.out.println("Hello there! This is a program which will help you to find out the time your vehicle takes to travel a certain distance with a certain speed.");
        System.out.println("Please enter the distance travelled by your vehicle below (without units please).");
        d = sc.nextInt();
        System.out.println("Please enter the speed at which your vehicle travels below (without units please).");
        s = sc.nextInt();
        t = d/s;
        System.out.println("The amount of time taken by your vehicle in accordance to my calculations is " + t + " units.");
    }
}