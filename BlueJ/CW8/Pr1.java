import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a,b,c,d,e,f,g;
        System.out.println("Please enter 1 for Pattern 1, 2 for Pattern 2, 3 for Pattern 3, 4 for Pattern 4 or 5 for Pattern 5 below.");
        int ch = sc.nextInt();
        d=1;
        switch(ch)
        {
            case 1:
                for (a=1;a<=7;a=a+2)
                {
                    for (b=1;b<d;b++)
                    {
                        System.out.print(" ");
                    }
                    d=d+1;
                    for (c=7;c>=a;c--)
                    {
                        System.out.print("*");
                    }
                    System.out.println();
                }
                break;
            case 2:
                for (a=9;a>=1;a=a-2)
                {
                    for (b=1;b<d;b++)
                    {
                        System.out.print(" ");
                    }
                    d=d+1;
                    for (c=1;c<=a;c++)
                    {
                        System.out.print(c);
                    }
                    System.out.println();
                }
                d=d-1;
                for (a=3;a<=9;a=a+2)
                {
                    d=d-1;
                    for (b=1;b<d;b++)
                    {
                        System.out.print(" ");
                    }
                    for (c=1;c<=a;c++)
                    {
                        System.out.print(c);
                    }
                    System.out.println();
                }
                break;
            case 3:
                e=1;
                for (a=5;a>=1;a--)
                {
                    for (c=1;c<e;c++)
                    {
                        System.out.print(" ");
                    }
                    e=e+1;
                    for (b=1;b<=a;b++)
                    {
                        System.out.print(b);
                    }
                    for (d=1;d<a;d++)
                    {
                        System.out.print(d);
                    }
                    System.out.println();
                }
                break;
            case 4:
                e=1;
                f=1;
                for (a=5;a>=1;a--)
                {
                    for (c=1;c<e;c++)
                    {
                        System.out.print(" ");
                    }
                    e=e+1;
                    for (b=a;b>=f;b--)
                    {
                        System.out.print((char)(b+96));
                    }
                    for (d=1;d<=a;d++)
                    {
                        System.out.print(d);
                    }
                    System.out.println();
                }
                break;
            case 5:
                e=1;
                f=1;
                for (a=5;a>=1;a--)
                {
                    if (a%2!=0)
                    {
                        for (c=1;c<e;c++)
                        {
                            System.out.print(" ");
                        }
                        e=e+1;
                        for (b=a;b>=f;b--)
                        {
                            System.out.print((char)(b+96));
                        }
                        for (d=2;d<=a;d++)
                        {
                            System.out.print((char)(d+96));
                        }
                    }
                    else
                    {
                        for (c=1;c<e;c++)
                        {
                            System.out.print(" ");
                        }
                        e=e+1;
                        for (b=a;b>=f;b--)
                        {
                            System.out.print(b);
                        }
                        for (d=2;d<=a;d++)
                        {
                            System.out.print(d);
                        }
                    }
                    System.out.println();
                }
                break;
        }
    }
}