import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Well, hello there and welcome to this program. Her we shall input many numbers and display the smallest and biggest ones.");
        System.out.println("Please enter the number of numbers you would like to input below.");
        int nn = sc.nextInt();
        int a[] = new int[nn];
        for (int c=0;c<nn;c++)
        {
            System.out.println((c+1)+". Please enter you number below.");
            a[c] = sc.nextInt();
        }
        System.out.print("The numbers you had input are ");
        for (int c=0;c<nn;c++)
        {
            System.out.print(a[c]+", ");
        }
        System.out.println("");
        int b = a[1];
        int z = a[1];
        for (int c=0;c<nn;c++)
        {
            if (b<a[c])
            {
                b = a[c];
            }
            if (z>a[c])
            {
                z = a[c];
            }
        }
        System.out.println("The smallest number you had input is "+z+" and the biggest number you had input is "+b);
    }
}