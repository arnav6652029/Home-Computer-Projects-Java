import java.util.*;
class MATTER
{
    Scanner sc = new Scanner(System.in);
    int a;
    int b;
    int amt[][];
    MATTER(int m, int n)
    {
        amt = new int[m][n];
        a = m;
        b = n;
    }
    void fnGET()
    {
        System.out.println("You can enter "+(a*b)+" integers.");
        int no = 1;
        for(int h=0;h<a;h++)
        {
            for(int i=0;i<b;i++)
            {
                System.out.println(no+". Please enter your number below: ");
                amt[h][i] = sc.nextInt();
                no = no+1;
            }
        }
    }
    void fnDISPLAY()
    {
        System.out.println("All the numbers you have input are: ");
        for(int h=0;h<a;h++)
        {
            for(int i=0;i<b;i++)
            {
                System.out.print(amt[h][i]+", ");
            }
            System.out.println("");
        }
    }
    void fnSORTMAT()
    {
        int ar[] = new int[a*b];
        int no = 0;
        for(int h=0;h<a;h++)
        {
            for(int i=0;i<b;i++)
            {
                ar[no] = amt[h][i];
                no = no+1;
            }
        }
        int min,temp,pmin;
        for(int h=0;h<a*b;h++)
        {
            min = ar[h];
            pmin = h;
            for(int i=h+1;i<a*b;i++)
            {
                if(ar[i]<min)
                {
                    min = ar[i];
                    pmin = i;
                }
            }
            temp = ar[h];
            ar[h] = ar[pmin];
            ar[pmin] = temp;
        }
        no = 0;
        for(int h=0;h<a;h++)
        {
            for(int i=0;i<b;i++)
            {
                amt[h][i] = ar[no];
                no = no+1;
            }
        }
    }
    void main()
    {
        int c,d;
        System.out.println("Please enter the length of the matrix: ");
        c = sc.nextInt();
        System.out.println("Please enter the breadth of the matrix: ");
        d = sc.nextInt();
        MATTER ob = new MATTER(c,d);
        ob.fnGET();
        ob.fnDISPLAY();
        ob.fnSORTMAT();
        System.out.println("In ascending order: ");
        ob.fnDISPLAY();
    }
}