import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Well, hello there and welcome to this program.");
        System.out.println("Here we shall input many numbers and display all numbers. divisible by both 5 and 10!");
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
        System.out.print("All the numbers you had input which are divisible by both 5 and 10 are ");
        for (int c=0;c<nn;c++)
        {
            if (a[c]%10==0)
            {
                System.out.print(a[c]+", ");
            }
        }
        System.out.println("");
        System.out.print("All the numbers you had input which are divisible only by 5 and not 10 are ");
        for (int c=0;c<nn;c++)
        {
            if ((a[c]%5==0)&&(a[c]%10!=0))
            {
                System.out.print(a[c]+", ");
            }
        }
        System.out.println("");
        System.out.print("All the numbers you had input which are neither divisble by 5 or 10 are ");
        for (int c=0;c<nn;c++)
        {
            if (a[c]%5!=0)
            {
                System.out.print(a[c]+", ");
            }
        }
        System.out.println("");
    }
}