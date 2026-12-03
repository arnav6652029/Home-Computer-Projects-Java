import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Welcome to this program!");
        System.out.println("Here, you may enter n Number of Names and give us a Magical Letter!");
        System.out.println("However, you need to ensure that the First Letter of all Names and the Magical Letter is Capitalized!");
        System.out.println("We shall give you all the Names which start with your Magical Letter!");
        System.out.println("So, what is your Magical Letter! Let us know below: ");
        char ml = sc.next().charAt(0);
        System.out.println("And how many Names would you like to enter! Please tell us below: ");
        int non = sc.nextInt();
        System.out.println("Okay! Here we go!");
        String an[] = new String[non];
        char ch;
        int temp = 0;
        for(int h=0;h<non;h++)
        {
            temp = temp+1;
            System.out.println(temp+". Please enter your First Name below: ");
            String x = sc.nextLine();
            an[h] = x;
        }
        System.out.println("Now that all your Names have been taken, we will utilize your Magical Letter!");
        System.out.print("All the Magical Names are: ");
        for(int h=0;h<non;h++)
        {
            ch = an[h].charAt(0);
            if(ch==ml)
            {
                System.out.print(an[h]+", ");
            }
        }
        System.out.println("");
        System.out.println("Thank You!");
    }
}