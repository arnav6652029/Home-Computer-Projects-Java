import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n,nn,e,o,s,p;
        System.out.println("Well, hello there and welcome to this program.");
        System.out.println("Here, we shall only display the prime numbers.");
        System.out.println("Please enter the number of numbers you would like to input below.");
        nn = sc.nextInt();
        int a[] = new int[nn];
        int b[] = new int[nn];
        e = 1;
        p = 0;
        int m = 1;
        int l = 1;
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
        System.out.print("All the prime numbers you had input are ");
        for (int c=0;c<nn;c++)
        {
            o = 0;
            for (int d=1;d<=a[c];d++)
            {
                if (a[c]%d==0)
                {
                    o=o+1;
                }
            }
            if (o==2)
            {
                System.out.print(a[c]+", ");
            }
        }
    }
}