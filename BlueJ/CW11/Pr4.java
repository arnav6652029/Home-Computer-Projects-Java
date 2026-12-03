import java.util.*;
class Pr4
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("hello there and welcome to this program. here we shall test for Bizarre Number. please enter number below.");
        int n = sc.nextInt();
        int a = n;
        int f = 0;
        while(a!=0)
        {
            int d = a%10;
            a = a/10;
            if (d%2==0)
            {
                f = f+1;
                break;
            }
        }
        if (f==0)
        {
            System.out.println(n+" is a Bizarre Number!");
        }
        else
        {
            System.out.println(n+" is not a Bizzare number");
        }
    }
}