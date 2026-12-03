import java.util.*;
class Pr1
{
    void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        double n;
        System.out.println("Well, hello there and welcome to this number check program. ");
        System.out.println("Here, you can just enter a number and we will tell you whether it is +ve, -ve or 0.");
        System.out.println("Please enter your number below.");
        n = sc.nextDouble();
        if (n>0)
        {
            System.out.println("Well, "+n+" is definetly positive!");
        }
        else if (n<0)
        {
            System.out.println("Oooh, "+n+" is negative!");
        }
        else
        {
            System.out.println("You can't do that to me! "+n+" is zero!");
        }
    }
}