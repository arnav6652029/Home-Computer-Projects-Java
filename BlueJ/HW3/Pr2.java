import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        double cn,u,c;
        c = 0.0;
        System.out.println("Hello there and welcome to this program!");
        System.out.println("Here, we shall tell you the amount of charges you are legally needed to pay for electricity.");
        System.out.println("Please enter your name to continue. You have give it below.");
        String n= sc.nextLine();
        System.out.println("Okay! Please enter your consumer number below too!");
        cn = sc.nextDouble();
        System.out.println("Thank You. Also, Please enter the number of units you consumed in a month below.");
        u = sc.nextDouble();
        if (u<=100)
        {
            c = u*4.8;
                    }
        if (u>100 && u<=300)
        {
            c = (100*4.8)+((u-100)*5.5);
                    }
        if (u>300 && u<=600)
        {
            c = (100*4.8)+(200*5.5)+ ((u-300)*6.8);
                    }
        if (u>600 && u<=1200)
        {
            c = (100*4.8)+(200*5.5)+(300*6.8)+((u-600)*7.5);
        }
        System.out.println("Well, you are going to have to pay Rs." + c + " for the " + u + " units you consumed!");
    }
}