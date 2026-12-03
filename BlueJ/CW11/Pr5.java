import java.util.*;
class Pr5 
{
    void main(String args[])
    {
        Pr5 ob = new Pr5();//object creation
        Scanner sc = new Scanner(System.in);//scanner input creation
        System.out.println("Hello there and welcome to this program. Here we shall test for Emirp Number. Please enter number below.");
        int n = sc.nextInt();
        int r = ob.reverse(n);
        int p1 = ob.prime(n);
        int p2 = ob.prime(r);
        boolean p3 = ob.prime2(n);
        boolean p4 = ob.prime2(r);
        if (p1==2 && p2==2)
        {
            System.out.println(n+" is an Emirp Number!");
        }
        else
        {
            System.out.println(n+" is not an Emirp Number!");
        }if (p3==true && p4==true)
        {
            System.out.println(n+" is an Emirp Number!");
        }
        else
        {
            System.out.println(n+" is not an Emirp Number!");
        }
    }
    int reverse(int x)
    {
        int a = x;
        int b = 0;
        int c = 0;
        while(a!=0)
        {
            b = a%10;
            a = a/10;
            c = (c*10)+b;
        }
        return c;
    }
    int prime(int y)
    {
        int c = 0;
        for (int a=1;a<=y;a++)
        {
            if (y%a==0)
            {
                c = c+1;
            }
        }
        return c;
    }
    boolean prime2(int z)
    {
        int c = 0;
        for (int a=1;a<=z;a++)
        {
            if (z%a==0)
            {
                c = c+1;
            }
        }
        if (c==2)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}