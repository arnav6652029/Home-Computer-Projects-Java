import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there, here we will do Selection Sorting of an Array where you will enter n numbers. Enter Value of n below.");
        int nn = sc.nextInt();
        int ar[] = new int[nn];
        for (int a=0;a<nn;a++)
        {
            System.out.println((a+1)+". Please enter your number below.");
            ar[a] = sc.nextInt();
        }
        System.out.print("Here is the entire array(unsorted): ");
        for (int a=0;a<nn;a++)
        {
            System.out.print(ar[a]+", ");
        }
        System.out.println("");
        int z = 0;
        int x = 0;
        int t = 0;
        int pos = 0;
        for (int a=0;a<nn;a++)
        {
            x = ar[a];
            pos=a;
            for (int b=a+1;b<nn;b++)
            {
                if (ar[b]<x)
                {
                    x = ar[b];
                    pos = b;
                }
            }
            t = ar[a];
            ar[a] = ar[pos];
            ar[pos] = t;
        }
        System.out.print("Here is the entire array(sorted): ");
        for (int a=0;a<nn;a++)
        {
            System.out.print(ar[a]+", ");
        }
        System.out.println("");
    }
}