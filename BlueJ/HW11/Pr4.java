import java.util.*;
class Pr4 
{
    void main(String args[])
    {
        Pr4 ob = new Pr4();//object creation
        Scanner sc = new Scanner(System.in);//scanner input creation
        System.out.println("Hello there and welcome to this program. Here we shall test give you the product of all Perfect Numbers. You can enter 20 no.s");
        long p = 1;
        for (int f=1;f<=20;f++)
        {
            System.out.println(f+". Please enter your number below.");
            int n = sc.nextInt();
            int p1 = perfect(n);
            if(p1==n)
            {
                p = p*n;
            }
        }
        System.out.println("The product of the perfect numbers you had input is "+p+"!");
    }
    int perfect(int y)
    {
        int c = 0;
        for (int a=1;a<y;a++)
        {
            if (y%a==0)
            {
                c = c+a;
            }
        }
        return c;
    }
}