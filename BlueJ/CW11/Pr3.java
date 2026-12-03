import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there and welcome to this program. here, we shall test for Magic Number.");
        System.out.println("Please enter your number below.");
        int n = sc.nextInt();
        int nd = n;
        int s = nd;
        while(s>9)
        {
            nd = s;
            s = 0;
            while (nd!=0)
            {
                int a = nd%10;
                nd = nd/10;
                s = s+a;
            }
        }
        if (s==1)
        {
            System.out.println(n+" was the number and the sum of it's digits is eventually 1. Therefore, it is a Magic Number.");
        }
        else
        {
            System.out.println(n+" was the number and the sum of it's digits is eventually "+s+". Therefore, it is not a Magic Number.");
        }
    }
}