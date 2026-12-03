import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n,nn,e,o,s,p;
        System.out.println("Well, hello there and welcome to this program.");
        System.out.println("Here, we shall give you the sum of all even numbers and product of all odd numbers.");
        System.out.println("Please enter the number of numbers you would like to input below.");
        nn = sc.nextInt();
        int a[] = new int[nn];
        s = 0;
        p = 1;
        for (int c=0;c<nn;c++)
        {
            System.out.println(c+". Please enter your number below.");
            a[c] = sc.nextInt();
        }
        for (int c=0;c<nn;c++)
        {
            if (c%2==0)
            {
                s = s+a[c];
            }
            else
            {
                p = p*a[c];
            }
        }
        System.out.println("The sum of all even position numbers is "+s+" and the product of all odd position numbers is "+p+"!");
        System.out.print("All the numbers you had input are ");
        for (int c=0;c<nn;c++)
        {
            System.out.print(a[c]+", ");
        }
    }
}