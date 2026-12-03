import java.util.*;
class Pr4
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
            for(int i=0;i<nn-1;i++)
            {
                if(ar[i].compareTo(ar[i+1])>0)
                {
                    String temp = ar[i];
                    ar[i] = ar[i+1];
                    ar[i+1] = temp;
                }
            }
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
            for(int i=0;i<nn-1;i++)
            {
                if(dr[i].compareTo(dr[i+1])<0)
                {
                    String temp = dr[i];
                    dr[i] = dr[i+1];
                    dr[i+1] = temp;
                }
            }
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