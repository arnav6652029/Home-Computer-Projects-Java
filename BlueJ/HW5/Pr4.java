import java.util.*;
class Pr4
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n1,i,s,p;
        System.out.println("Well, hello there. I welcome you to this program! ");
        System.out.println("Here, I shall tell you the product and sum of the factor of a number you input!");
        System.out.println("Please enter your number below.");
        n1 = sc.nextInt();
        s = 0;
        p = 1;
        for (i=1;i<=n1;i++)
        {
            if (n1%i==0)
            {
                s = s+i;
                p = p*i;
            }
        }
        System.out.println("The sum of the factors of the number is "+s);
        System.out.println("And the product of the factors of the number is "+p);
    }
}
