import java.util.*;
class Pr7
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Pr7 ob = new Pr7();
        System.out.println("Hello there! Please enter the length of the array: ");
        int nn = sc.nextInt();
        int m[][] = new int[nn][nn];
        int temp = 1;
        for(int h=0;h<nn;h++)
        {
            for(int i=0;i<nn;i++)
            {
                System.out.println(temp+". Please enter your number below: ");
                m[h][i]=sc.nextInt();
                temp = temp+1;
            }
        }
        System.out.println("All the numbers you input are: ");
        for(int h=0;h<nn;h++)
        {
            for(int i=0;i<nn;i++)
            {
                System.out.print(m[h][i]+" ");
            }
            System.out.println("");
        }
        int p[] = new int[nn*nn];
        int a;
        int b = 0;
        for(int h=0;h<nn;h++)
        {
            for(int i=0;i<nn;i++)
            {
                a = ob.prime(m[h][i]);
                if(a==2)
                {
                    p[b] = m[h][i];
                    b = b+1;
                }
            }
        }
        System.out.println("All the Prime Numbers you input are: ");
        for(int i=0;i<b-1;i++)
        {
            if(i!=b-2)
            {
                System.out.print(p[i]+", ");
            }
            else
            {
                System.out.print(p[i]+" and "+p[i+1]);
            }
        }
        System.out.println("");
        System.out.println("Thank You!");
    }
    int prime(int x)
    {
        int a = 0;
        for(int h=1;h<=x;h++)
        {
            if(x%h==0)
            {
                a = a+1;
            }
        }
        return a;
    }
}