import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Welcome to this program!");
        System.out.println("We are goiing to Sort an Array! Youc an enter as many number of elements as you want!");
        System.out.println("Please enter the number of words in CAPS you want to input below: ");
        int nn = sc.nextInt();
        System.out.println("All right!");
        String ar[] = new String[nn];
        String dr[] = new String[nn];
        int snp = 0;
        for(int h=0;h<nn;h++)
        {
            System.out.println((h+1)+". Please enter your word below: ");
            ar[h] = sc.next();
            dr[h] = ar[h];
        }
        for(int h=0;h<nn;h++)
        {
            String np = ar[h];
            snp = h;
            for(int i=h+1;i<nn;i++)
            {
                if(ar[snp].compareTo(ar[i])>0)
                {
                    snp = i;
                }
            }
            String temp = ar[snp];
            ar[snp] = np;
            ar[h] = temp;
        }
        System.out.println("The words you entered in ascending order are: ");
        for(int h=0;h<nn;h++)
        {
            System.out.print(ar[h]+", ");
        }
        System.out.println("");
        snp = 0;
        for(int h=0;h<nn;h++)
        {
            String np = dr[h];
            snp = h;
            for(int i=h+1;i<nn;i++)
            {
                if(dr[snp].compareTo(dr[i])<0)
                {
                    snp = i;
                }
            }
            String temp = dr[snp];
            dr[snp] = np;
            dr[h] = temp;
        }
        System.out.println("The words you entered in descending order are: ");
        for(int h=0;h<nn;h++)
        {
            System.out.print(dr[h]+", ");
        }
        System.out.println("");
        System.out.println("Thank You!");
    }
}