import java.util.*;
class Pr3 
{
    void main(String args[])
    {
        Pr3 ob = new Pr3();//object creation
        Scanner sc = new Scanner(System.in);//scanner input creation
        System.out.println("Hello there and welcome to this program. Here we shall test give you the sum of all Prime Numbers. You can enter 50 no.s");
        int s = 0;
        for (int f=1;f<=50;f++)
        {
            System.out.println(f+". Please enter your number below.");
            int n = sc.nextInt();
            int p1 = prime(n);
            if(p1==2)
            {
                s = s+n;
            }
        }
        System.out.println("The sum of the prime numbers you had input is "+s+"!");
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
}