import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello, welcome to this program. Here we are going to check for unique number.");
        System.out.println("Please enter your number below");
        int n = sc.nextInt();
        int a,b,c,d,x,z;
        x = 0;
        for (int i=0;i<=9;i++)
        {
            c = 0;
            a = n;
            while(a!=0)
            {
                d = a%10;
                a = a/10;
                if (d==i)
                {
                    c = c+1;
                }
            }
            if (c>1)
            {
                x = x+1;
                break;
            }
        }
        if (x==0)
        {
            System.out.println(n+" is a unique number!");
        }
        else
        {
            System.out.println(n+" is not a unique number!");
        }
    }
}