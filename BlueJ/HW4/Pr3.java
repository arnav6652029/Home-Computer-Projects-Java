import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        double a1,a2,n;
        String ch;
        n = 0.0;
        System.out.println("Well, hello there and welcome to this program.");
        System.out.println("Here, we shall allow you to choose between two options. Both of them are listed below.");
        System.out.println("1. Check whether Complementary or Not(c).");
        System.out.println("2. Check whether Supplementary or Not(s).");
        System.out.println("Choose between them by giving c or s respectively below.");
        ch = sc.nextLine();
        a1 = 0.0;
        a2 = 0.0;
        switch(ch)
        {
            case "c":
                System.out.println("Please enter your first angle below.");
                a1 = sc.nextDouble();
                System.out.println("Please enter your second angle below.");
                a2 = sc.nextDouble();
                n = a1+a2;
                if (n==90)
                {
                    System.out.println("That took some time. However, you have a Complementary Angle with you!");
                }
                else
                {
                    System.out.println("That took some time. However, you do not have a Complementary Angle with you!");
                }
                break;
            case "s":
                System.out.println("Please enter your first angle below.");
                a1 = sc.nextDouble();
                System.out.println("Please enter your second angle below.");
                a2 = sc.nextDouble();
                n = a1+a2;
                if (n==180)
                {
                    System.out.println("That took some time. However, you have a Supplementary Angle with you!");
                }
                else
                {
                    System.out.println("That took some time. However, you do not have a Supplementary Angle with you!");
                }
                break;
            default:
                System.out.println("Please enter a valid choice next time.");
        }
    }
}