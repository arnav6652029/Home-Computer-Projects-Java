import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int c,t,g,a;
        System.out.println("Hello there and welcome to this program!");
        System.out.println("Here, we shall tell you the amount of INCOME TAX you are legally needed to pay.");
        System.out.println("Please enter your age to continue. You have give it below.");
        a = sc.nextInt();
        System.out.println("Okay! Please enter your gender below too! If you are male, type 1 and if female, type 2!");
        g = sc.nextInt();
        if (a>65 || g==2)
        {
            System.out.println("Wrong Category!");
        }
        else
        {
            System.out.println("Please enter your Annual Income below.");
            c = sc.nextInt();
            if (c<160000)
            {
                System.out.println("Well, you are not needed to pay Income Tax as you have an Annual Income less than 1,60,000!");
            }
            if (c>=160000 && c<500000)
            {
                t = (c-160000)*10/100;
                System.out.println("Well, you have to pay Income Tax. You have to pay Rs." + t + " as Income Tax!");
                System.out.println("Thank You!");
            }
            if (c>=500000 && c<800000)
            {
                t = ((c-500000)*20/100)+34000;
                System.out.println("Well, you have to pay Income Tax. You have to pay Rs." + t + " as Income Tax!");
                System.out.println("Thank You!");
            }
            else
            {
                t = ((c-800000)*30/100)+65000;
                System.out.println("Well, you have to pay Income Tax. You have to pay Rs." + t + " as Income Tax!");
                System.out.println("Thank You!");
            }
        }
    }
}