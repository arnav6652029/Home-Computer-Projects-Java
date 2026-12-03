import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Please enter the length of the matrix: ");
        int nn = sc.nextInt();
        int temp = 1;
        int sum = 0;
        int m[][] = new int[nn][nn];
        int column[] = new int[nn];
        int row[] = new int[nn];
        for(int h=0;h<nn;h++)
        {
            for(int i=0;i<nn;i++)
            {
                System.out.println(temp+". Please enter your number below: ");
                m[h][i] = sc.nextInt();
                temp = temp+1;
            }
        }
        System.out.println("All the numbers you input are: ");
        for(int h=0;h<nn;h++)
        {
            for(int i=0;i<nn;i++)
            {
                System.out.print(m[h][i]+" ");
            }
            System.out.println("");
        }
        for(int h=0;h<nn;h++)
        {
            for(int i=0;i<nn;i++)
            {
                row[h] = row[h]+m[h][i];
                column[h] = column[h]+m[i][h];
            }
        }
        temp = 1;
        for(int h=0;h<nn;h++)
        {
            System.out.println("Column "+temp+": "+column[h]);
            temp = temp+1;
        }
        temp = 1;
        for(int h=0;h<nn;h++)
        {
            System.out.println("Row "+temp+": "+row[h]);
            temp = temp+1;
        }
        System.out.println("Thank You!");
    }
}