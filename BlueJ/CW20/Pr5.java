import java.util.*;
class Pr5
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! YOu can enter n number of numbers!");
        System.out.println("Please enter the value of n: ");
        int s = sc.nextInt();
        int nn = s*s;
        int fm[][] = new int[s][s];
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
        for(int h=0;h<s;h++)
        {
            for(int i=0;i<s;i++)
            {
                fm[h][i] = m[i][h];
            }
        }
        System.out.println("All the numbers you had input finally reversed are: ");
        for(int h=0;h<s;h++)
        {
            for(int i=0;i<s;i++)
            {
                System.out.print(fm[h][i]+", ");
            }
            System.out.println("");
        }
    }
}