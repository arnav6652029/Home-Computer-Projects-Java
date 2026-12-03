import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Well, hello there and welcome to this program.");
        System.out.println("Here we shall input many numbers and display the sums of the factors of the numbers you will input.");
        System.out.println("Please enter the number of numbers you would like to input below.");
        int nn = sc.nextInt();
        int a[] = new int[nn];
        int z = 0;
        for (int c=0;c<nn;c++)
        {
            System.out.println((c+1)+". Please enter you number below.");
            a[c] = sc.nextInt();
        }
        System.out.print("The numbers you had input are ");
        for (int e=0;e<nn;e++)
        {
            System.out.print(a[e]+", ");
        }
        System.out.println("");
        System.out.print("The sums of the factors of the numbers you had input are ");
        for (int f=0;f<nn;f++)
        {
            for (int d=1;d<=a[f];d++)
            {
                if (a[f]%d==0)
                {
                    z = z+d;
                }
            }
            System.out.print(z+", ");
            z = 0;
        }
        System.out.println("respectively.");
    }
}