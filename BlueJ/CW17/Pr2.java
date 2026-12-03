import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Welcome to this program!");
        System.out.println("We are goiing to Sort an Array! Youc an enter as many number of elements as you want!");
        System.out.println("Please enter the number of numbers you want to input below: ");
        int nn = sc.nextInt();
        System.out.println("All right!");
        int ar[] = new int[nn];
        int dr[] = new int[nn];
        int snp = 0;
        for(int h=0;h<nn;h++)
        {
            System.out.println((h+1)+". Please enter your number below: ");
            ar[h] = sc.nextInt();
            dr[h] = ar[h];
        }
        for(int h=0;h<nn;h++)
        {
            int np = ar[h];
            snp = h;
            for(int i=h+1;i<nn;i++)
            {
                if(ar[snp]>ar[i])
                {
                    snp = i;
                }
            }
            int temp = ar[snp];
            ar[snp] = np;
            ar[h] = temp;
        }
        System.out.println("The numbers you entered in ascending order are: ");
        for(int h=0;h<nn;h++)
        {
            System.out.print(ar[h]+", ");
        }
        System.out.println("");
        snp = 0;
        for(int h=0;h<nn;h++)
        {
            int np = dr[h];
            snp = h;
            for(int i=h+1;i<nn;i++)
            {
                if(dr[snp]<dr[i])
                {
                    snp = i;
                }
            }
            int temp = dr[snp];
            dr[snp] = np;
            dr[h] = temp;
        }
        System.out.println("The numbers you entered in descending order are: ");
        for(int h=0;h<nn;h++)
        {
            System.out.print(dr[h]+", ");
        }
        System.out.println("");
        System.out.println("Thank You!");
    }
}