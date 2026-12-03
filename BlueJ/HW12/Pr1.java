import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Pr1 ob = new Pr1();
        System.out.println("Hello there and welcome to this program. ");
        System.out.println("Here we shall tell you the greater number out of two numbers and the letter which comes after the other one.");
        System.out.println("Please enter the value of first number as per your choice below.");
        int n1 = sc.nextInt();
        System.out.println("Please enter the value of second number as per your choice below.");
        int n2 = sc.nextInt();
        System.out.println("Please enter the first letter as per your choice below.");
        char l1 = sc.next().charAt(0);
        System.out.println("Please enter the second letter as per your choice below.");
        char l2 = sc.next().charAt(0);
        System.out.println("Do you want to do the first one or second one? if first enter 1 or else enter 2 below.");
        int ch = sc.nextInt();
        if (ch==1)
        {
            ob.compare(n1,n2);
        }
        else if(ch==2)
        {
            ob.compare(l1,l2);
        }
        else
        {
            System.out.println("You have enter a wrong value. Please try again later.");
        }
    }
    void compare(int n1,int n2)
    {
        if(n1<n2)
        {
            System.out.println("The greater of the number out of "+n1+" and "+n2+" is "+n2+"!");
        }
        else if(n2<n1)
        {
            System.out.println("The greater of the number out of "+n1+" and "+n2+" is "+n1+"!");
        }
        else
        {
            System.out.println("Both the values are same!");
        }
    }
    void compare(char l1, char l2)
    {
        int x = l1;
        int y = l2;
        if(x>y)
        {
            System.out.println(l1+" has a higher numeric value than "+l2+"!");
        }
        else if(x<y)
        {
            System.out.println(l2+"  has a higher numeric value than "+l1+"!");
        }
        else
        {
            System.out.println(l1+" and "+l2+" have the same numeric value!");
        }
    }
}