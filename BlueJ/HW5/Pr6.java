import java.util.*;
class Pr6
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n1,i,s,p;
        System.out.println("Well, hello there. I welcome you to this program! ");
        System.out.println("Here, I shall tell you the product of the odd factor of a number you input and also the sum of all even factors!");
        System.out.println("Please enter your number below.");
        n1 = sc.nextInt();
        s = 0;
        p = 1;
        for (i=1;i<=n1;i++)
        {
            if (n1%i==0)
            {
                if (i%2==0)
                {
                    s = s+i;
                }
                else
                {
                    p = p*i;
                }
            }
        }
        System.out.println("The sum of the even factors of the number is "+s);
        System.out.println("And the product of the odd factors of the number is "+p);
    }
}