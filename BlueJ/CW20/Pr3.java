import java.util.*;
class Pr3
{
    void mian(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! You can enter n*n number of numbers!");
        System.out.println("Please enter the value of n below: ");
        int s = sc.nextInt();
        int nn = s*s;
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
        int ar[] = new int[nn];
        int x = 0;
        for(int h=0;h<s;h++)
        {
            for(int i=0;i<s;i++)
            {
                ar[x] = m[h][i];
                x = x+1;
            }
        }
        int max,pmax,temp;
        for(int h=0;h<nn;h++)
        {
            max = ar[h];
            pmax = h;
            for(int i=h+1;i<nn;i++)
            {
                if(max<ar[i])
                {
                    max = ar[i];
                    pmax = i;
                }
            }
            temp = ar[h];
            ar[h] = max;
            ar[pmax] = temp;
        }
        x = 0;
        for(int h=0;h<s;h++)
        {
            for(int i=0;i<s;i++)
            {
                m[h][i] = ar[x];
                x = x+1;
            }
        }
        System.out.println("All the numbers you had input in descending order are: ");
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