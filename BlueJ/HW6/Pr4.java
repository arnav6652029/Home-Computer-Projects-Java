import java.util.*;
class Pr4
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n,i,j,p,s,a,b;
        System.out.println("Well, hello there. I welcome you to this program! ");
        System.out.println("Here, I shall tell you the sum of the last digits of the number you input.");
        System.out.println("Please enter the number of numbers you want to input below.");
        n = sc.nextInt();
        p = 0;
        for (j=1;j<=n;j++)
        {
            System.out.println(j+". Please enter your number below.");
            s = sc.nextInt();
            a = s%10;
            p = p+a;
        }
        System.out.println("The sum of the last digits of the numbers you input is "+p);
    }
}