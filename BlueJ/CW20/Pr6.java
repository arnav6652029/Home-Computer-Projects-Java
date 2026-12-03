import java.util.*;
class Pr6
{
    void main()
    {
        Pr6 ob = new Pr6();
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Please enter your attempted Circular Prime Number below: ");
        int n = sc.nextInt();
        int fn = n;
        int nd = 0;
        while(fn!=0)
        {
            fn = fn/10;
            nd = nd+1;
        }
        System.out.println("ND: "+nd);
        fn = n;
        int ar[] = new int[nd];
        int z = 0;
        int nn = 0;
        int y = 0;
        while(fn!=0)
        {
            y = (y*10)+fn%10;
            fn = fn/10;
        }
        fn = y;
        while(fn!=0)
        {
            ar[z] = fn%10;
            z = z+1;
            fn = fn/10;
        }
        int counter = 0;
        int x = 0;
        for(int h=0;h<nd;h++)
        {
            nn = 0;
            for(int i=h;i<nd;i++)
            {
                nn = (nn*10)+ar[i];
            }
            for(int j=0;j<h;j++)
            {
                nn = (nn*10)+ar[j];
            }
            counter = ob.prime(nn);
            if(counter!=2)
            {
                x = 1;
                break;
            }
        }
        if(x==1)
        {
            System.out.println("Sorry! Not a circular prime number!");
        }
        else if(x==0)
        {
            System.out.println("Well, it is a Circular Prime Number!");
        }
    }
    int prime(int n)
    {
        int counter = 0;
        for(int h=1;h<=n;h++)
        {
            if(n%h==0)
            {
                counter = counter+1;
            }
        }
        return counter;
    }
}