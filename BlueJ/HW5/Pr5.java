import java.util.*;
class Pr5
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n1,i,p;
        System.out.println("Well, hello there. I welcome you to this program! ");
        System.out.println("Here, I shall tell you the factorial of a number you input!");
        System.out.println("Please enter your number below.");
        n1 = sc.nextInt();
        p = 1;
        for (i=1;i<=n1;i++)
        {
            p = p*i;
        }
        System.out.println("And the factorial of the number is "+p);
    }
}
