import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n,nn,e,o,s,p;
        System.out.println("Well, hello there and welcome to this program.");
        System.out.println("Here, we shall give you the product of all even numbers and product of all odd numbers separately.");
        System.out.println("Please enter the number of numbers you would like to input below.");
        nn = sc.nextInt();
        int a[] = new int[nn];
        int b[] = new int[nn];
        e = 1;
        s = 1;
        p = 1;
        for (int c=0;c<nn;c++)
        {
            System.out.println(e+". Please enter your number below.");
            a[c] = sc.nextInt();
            e = e+1;
        }
        System.out.print("All the numbers you had input are ");
        for (int c=0;c<nn;c++)
        {
            System.out.print(a[c]+", ");
        }
        System.out.println("");
        System.out.print("Product of all the even numbers you had input is ");
        for (int c=0;c<nn;c++)
        {
            if (a[c]%2==0)
            {
                s=s*a[c];
            }
            else
            {
                p = p*a[c];
            }
        }
        System.out.println(s);
        System.out.print("And the product of all the odd numbers you had input is "+p);
    }
}