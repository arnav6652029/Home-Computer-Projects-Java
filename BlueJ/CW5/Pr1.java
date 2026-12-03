import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int not,i;
        String name;
        System.out.println("Hello there and welcome to this program. Here we shall write your name the number of times you want!");
        System.out.println("Please enter your name below.");
        name = sc.nextLine();
        System.out.println("Hmm. Now enter the number of times you want it to be written.");
        not = sc.nextInt();
        System.out.println("");
        System.out.println("For the moment of truth!");
        System.out.println("");
        for (i=1;i<=not;i++)
        {
            System.out.println(i+". Is your name "+ name+"?");
        }
    }
}