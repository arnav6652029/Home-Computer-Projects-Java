import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 for Pattern 1, 2 for Pattern 2, 3 for Pattern 3, 4 or for Pattern 4 below.");
        int ch = sc.nextInt();
        int k,l,m,n,o;
        switch(ch)
        {
            case 1:
                int a,b,c,d,e;
                c=1;
                for (a=1;a<5;a++)
                {
                    for (b=1;b<=a;b++)
                    {
                        System.out.print(c);
                        c=c+1;
                    }
                    System.out.println();
                }
                break;
            case 2:
                int f,g,h,i,j;
                h=1;
                for (f=1;f<5;f++)
                {
                    for (g=1;g<=f;g++)
                    {
                        System.out.print((char)(h+96));
                        h=h+1;
                    }
                    System.out.println();
                }
                break;
            case 3:
                for (k=5;k>=1;k--)
                {
                    if (k%2!=0)
                    {
                        for (l=1;l<=k;l++)
                        {
                            System.out.print((char)(l+96));
                        }
                    }
                    else
                    {
                        for (l=1;l<=k;l++)
                        {
                            System.out.print(l);
                        }
                    }
                    System.out.println();           
                }
                break;
            case 4:
                for (k=5;k>=1;k--)
                {
                    if (k%2!=0)
                    {
                        for (l=1;l<=k;l++)
                        {
                            System.out.print("*");
                        }
                    }
                    else
                    {
                        for (l=1;l<=k;l++)
                        {
                            System.out.print(l);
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