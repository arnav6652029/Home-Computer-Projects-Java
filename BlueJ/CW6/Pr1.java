import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        double s,a,b;
        a = 0.0;
        int d=1;
        for (b=1;b<20;b=b+2)
        {
            a=a+b/(d*d);
            d=d+1;
        }
        System.out.println("1/1 + 3/4 + 5/9 + 7/16......19/100 = "+a);
        int e,c,f;
        System.out.println("Well, hello there and welcome to this program where we do A+1 and A+2 until A+10. Please enter the value of A as your choice");
        f = sc.nextInt();
        c = 0;
        for (e=1;e<11;e++)
        {
            c = c+e+f;
        }
        System.out.println("The solution to your problem is "+c);
        double  g,h,i;
        System.out.println("Hi! I warmly welcome you to this program where we do 1/(A to the power of 1)+2/(A to the power of 2) upto 10/(A to the power of 10)");
        System.out.println("Please enter the value of A as per your choice below.");
        g = sc.nextInt();
        i = 0.0;
        for (h=1;h<11;h++)
        {
            i = i+(h/(Math.pow(g,h)));
        }
        System.out.println("The answer to that sum is "+i);
        double j,k,l,m;
        j = 0.0;
        System.out.println("I would like to invite you to this program where we do (A to the power of 1) + (A to the power of 3) upto A(to the power of B)");
        System.out.println("Please enter the value of A as per your choice below.");
        k = sc.nextDouble();
        System.out.println("And also enter the value of B as per your choice.");
        l = sc.nextDouble();
        for (m=1;m<=l;m=m+2)
        {
            j = j+(Math.pow(k,m));
        }
        System.out.println("The correct answer to this enquiry would be "+j);
        int n,o,p,q;
        n = 0;
        p = 1;
        for (o=2;o<21;o=o+2)
        {
            n = n+(o*p);
            p = p*-1;
        }
        System.out.println("2-4+6-8+10-12+14-16+18-20 = "+n);
    }
}