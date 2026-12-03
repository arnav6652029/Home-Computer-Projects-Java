import java.util.*;
class Pr1
{
    void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a,b,x,y,hcf,lcm;
        System.out.println("Welcome to this HCF and LCM finding program!");
        System.out.println("Please enter your first number below.");
        a = sc.nextInt();
        System.out.println("Okay! Fair enough. Now, please enter your second number below.");
        b = sc.nextInt();
        x = a;
        y = b;
        for (;x!=y;)
        {
            if (x>y)
            {
                x = x-y;
            }
            if (y>x)
            {
                y = y-x;
            }
        }
        hcf = x;
        lcm = (a*b)/hcf;
        System.out.println("Those are some tough digits right there. However, I am good at Math!");
        System.out.println("The HCF, I think, of those numbers is "+hcf);
        System.out.println("And the LCM is probably "+lcm+"!");
    }
}