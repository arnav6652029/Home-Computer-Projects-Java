import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 for Pattern 1, 2 for Pattern 2, 3 for Pattern 3, 4 for Pattern 4 or 5 for Pattern 5 below.");
        int ch = sc.nextInt();
        switch(ch)
        {
            case 1:
                int a,b,c,d,e;
                for (a=1;a<=5;a++)
                {
                    for (b=5;b>=a;b--)
                    {
                        System.out.print(b);
                    }
                    System.out.println();
                }
                break;
            case 2:
                int f,g,h,i,j;
                for (f=1;f<=5;f++)
                {
                    for (g=1;g<f;g++)
                    {
                        System.out.print(" ");
                    }
                    for (h=5;h>=f;h--)
                    {
                        System.out.print("*");
                    }
                    System.out.println();
                }
                break;
            case 3:
                int k,l,m,n,o;
                n=5;
                for (k=1;k<=5;k++)
                {
                    for (l=1;l<k;l++)
                    {
                        System.out.print(" ");
                    }
                    for (m=5;m>=k;m--)
                    {
                        System.out.print(n);
                    }
                    System.out.println();
                    n=n-1;
                }
                break;
            case 4:
                int p,q,r,s,t;
                for (p=7;p>=1;p=p-2)
                {
                    for (q=1;q<=p;q=q+2)
                    {
                        System.out.print(q);
                    }
                    System.out.println();
                }
                break;
            case 5:
                int u,v,w,x,y;
                y=0;
                for (u=1;u<=5;u++)
                {
                    for (v=1;v<=y;v++)
                    {
                        System.out.print(" ");
                    }
                    y=y+1;
                    for (w=5;w>=u;w--)
                    {
                        if (w%2!=0)
                        {
                            System.out.print("1");
                        }
                        else
                        {
                            System.out.print("0");
                        }
                    }
                    System.out.println();
                }
                break;
            default:
                System.out.println("Enter a valid option next time!");
                break;
        }
    }
}