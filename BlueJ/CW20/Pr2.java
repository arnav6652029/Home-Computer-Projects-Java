import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! YOu can enter n number of numbers!");
        System.out.println("Please enter the value of n: ");
        int s = sc.nextInt();
        int nn = s*s;
        int ar[] = new int[nn];
        int m[][] = new int[s][s];
        int no = 1;
        for(int h=0;h<s;h++)
        {
            for(int i=0;i<s;i++)
            {
                System.out.println(no+". Please enter your number below: ");
                no = no+1;
                m[h][i] = sc.nextInt();
            }
        }
        System.out.println("All the numbers you had input are: ");
        for(int h=0;h<s;h++)
        {
            for(int i=0;i<s;i++)
            {
                System.out.print(m[h][i]+", ");
            }
            System.out.println("");
        }
        int counter = 0;
        for(int h=0;h<s;h++)
        {
            ar[counter] = m[0][h];
            counter  = counter+1;
        }
        for(int h=1;h<s;h++)
        {
            ar[counter] = m[h][s-1];
            counter  = counter+1;
        }
        for(int h=s-2;h>0;h--)
        {
            ar[counter] = m[s-1][h];
            counter  = counter+1;
        }
        for(int h=s-1;h>0;h--)
        {
            ar[counter] = m[h][0];
            counter  = counter+1;
        }
        System.out.println("All the outer elemnts are: ");
        for(int h=0;h<counter;h++)
        {
            System.out.print(ar[h]+", ");
        }
        System.out.println("");
        int min,pmin,temp;
        for(int h=0;h<counter;h++)
        {
            min = ar[h];
            pmin = h;
            for(int i=h+1;i<counter;i++)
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
        System.out.println("All the outer elements in ascending order are: ");
        for(int h=0;h<counter;h++)
        {
            System.out.print(ar[h]+", ");
        }
        System.out.println("");
        counter = 0;
        for(int h=0;h<s;h++)
        {
            m[0][h] = ar[counter];
            counter  = counter+1;
        }
        for(int h=1;h<s;h++)
        {
            m[h][s-1] = ar[counter];
            counter  = counter+1;
        }
        for(int h=s-2;h>0;h--)
        {
            m[s-1][h] = ar[counter];
            counter  = counter+1;
        }
        for(int h=s-1;h>0;h--)
        {
            m[h][0] = ar[counter];
            counter  = counter+1;
        }
        System.out.println("Final Matrix: ");
        for(int h=0;h<s;h++)
        {
            for(int i=0;i<s;i++)
            {
                System.out.print(m[h][i]+", ");
            }
            System.out.println("");
        }
        System.out.println("Thank You!");
    }
}