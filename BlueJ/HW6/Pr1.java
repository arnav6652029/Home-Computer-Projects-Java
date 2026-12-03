import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n,i,j,p,s;
        System.out.println("Well, hello there. I welcome you to this program! ");
        System.out.println("Here, I shall tell you the sum of the factorial of 1 plus factorial of 2 till factorial of x");
        System.out.println("Please input value of x as per your choice below.");
        n = sc.nextInt();
        p = 1;
        s = 0;
        for (j=1;j<=n;j++)
        {
            for (i=1;i<=j;i++)
            {
                p = p*i;
            }
            s=s+p;
            p=1;
        }
        System.out.println("And the sum is "+s);
    }
}