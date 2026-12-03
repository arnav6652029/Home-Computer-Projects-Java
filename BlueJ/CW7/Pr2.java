import java.util.*;
class Pr2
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
                d=5;
                for (a=1;a<=5;a++)
                {
                    for (b=1;b<a;b++)
                    {
                        System.out.print(" ");
                    }
                    for (c=5;c>=a;c--)
                    {
                        System.out.print((char)(96+d));
                    }
                    System.out.println();
                    d=d-1;
                }
                break;
            case 2:
                int f,g,h,i,j;
                for (f=5;f>=1;f--)
                {
                    for (h=5;h>f;h--)
                    {
                        System.out.print(" ");
                    }
                    for (g=1;g<=f;g++)
                    {
                        System.out.print((char)(g+96));
                    }
                    System.out.println();
                }
                break;
            case 3:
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