import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello, welcome to this program. Here we are going to check for unique number.");
        System.out.println("Please enter your number below");
        int n = sc.nextInt();
        int a,b,c,x,z;
        z = 0;
        a = n;
        b = 0;
        while (a!=0)
        {
            b = b+1;
            a = a/10;
        }
        int ar[] = new int[b];
        b = 0;
        a = n;
        x = 0;
        while (a!=0)
        {
            c = a%10;
            ar[b] = c;
            a = a/10;
            b = b+1;
        }
        for (int d=0;d<b;d++)
        {
            a = ar[d];
            for (int e=d+1;e<b;e++)
            {
                if (ar[e]==ar[d])
                {
                    z = z+1;
                    x = ar[e];
                }
            }
        }
        if(z>0)
        {
            System.out.println(n+" was the number you had input and "+x+" is the digit that was repeated.");
            System.out.println("Therefore, "+n+" is not a unique number!");
        }
        else
        {
            System.out.println(n+" was the number you had input and no digit was repeated.");
            System.out.println("Therefore, "+n+" is a unique number!");
        }
    }
}