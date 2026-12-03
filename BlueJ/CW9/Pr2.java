import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Well, hello there and welcome to this program. Here we shall input many numbers and display all buzz numbers.");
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
        System.out.print("All the buzz numbers you had input are ");
        for (int c=0;c<nn;c++)
        {
            if ((a[c]%7==0)||(a[c]%10==7))
            {
                System.out.print(a[c]+", ");
            }
        }
    }
}