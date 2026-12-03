import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! YOu can enter n number of numbers!");
        System.out.println("Please enter the value of n: ");
        int nn = sc.nextInt();
        int ar[] = new int[nn];
        for(int h=0;h<nn;h++)
        {
            System.out.println((h+1)+". Please enter your number below: ");
            ar[h] = sc.nextInt();
        }
        System.out.println("All the numbers you had input are: ");
        for(int h=0;h<nn;h++)
        {
            System.out.print(ar[h]+", ");
        }
        System.out.println("");
        int min,pmin,temp;
        for(int h=0;h<nn;h++)
        {
            min = ar[h];
            pmin = h;
            for(int i=h+1;i<nn;i++)
            {
                if(min>ar[i])
                {
                    min = ar[i];
                    pmin = i;
                }
            }
            temp = ar[h];
            ar[h] = min;
            ar[pmin] = temp;
        }
        System.out.println("All the number you had input in ascending order are: ");
        for(int h=0;h<nn;h++)
        {
            System.out.print(ar[h]+", ");
        }
        System.out.println("");
        System.out.println("Thank You!");
    }
}