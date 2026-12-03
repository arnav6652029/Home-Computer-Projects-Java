import java.util.*;
class Pr1
{
    void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        int m;
        System.out.println("Hello there Student. Welcome to the TRUTH. You shall now know what grades you have achieved");
        System.out.println("The grades are as follows:");
        System.out.println("A = 80 or more");
        System.out.println("B = 60 - 79");
        System.out.println("C = 40 - 59");
        System.out.println("D = 40 below");
        System.out.println("Please enter your marks below.");
        m = sc.nextInt();
        if (m>=80)
        {
            System.out.println("Congratulations, Student! You got Grade A! Keep it up!");
        }
        if (m>59 && m<80)
        {
            System.out.println("Congratulations, Student! You got Grade B! Keep it up and get A next time!");
        }
        if (m>39 && m<60)
        {
            System.out.println("No worries Student. You passed but with a C Grade. You can do better next time!");
        }
        if (m<40)
        {
            System.out.println("You have to work hard. You have gotten a Grade D.");
        }
    }
}