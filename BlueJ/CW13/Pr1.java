import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there, here we will do Bubble Sorting of an Array where you will enter n numbers. Enter Value of n below.");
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
        for (int a=0;a<nn;a++)
        {
            for (int b=0;b<nn-1;b++)
            {
                if (ar[b]>ar[b+1])
                {
                    z = ar[b];
                    ar[b] = ar[b+1];
                    ar[b+1] = z;
                }
            }
        }
        System.out.print("Here is the entire array(sorted): ");
        for (int a=0;a<nn;a++)
        {
            System.out.print(ar[a]+", ");
        }
        System.out.println("");
    }
}