import java.util.*;
class Pr6
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Please enter the length of the array: ");
        int nn = sc.nextInt();
        int m[][] = new int[nn][nn];
        int temp = 1;
        for(int h=0;h<nn;h++)
        {
            for(int i=0;i<nn;i++)
            {
                System.out.println(temp+". Please enter your number below: ");
                m[h][i]=sc.nextInt();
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
        int b = 0;
        for(int h=0;h<nn;h++)
        {
            for(int i=0;i<nn;i++)
            {
                if(m[h][i]!=m[i][h])
                {
                    b = b+1;
                }
            }
        }
        if(b==0)
        {
            System.out.println("Symmetric Matrix!");
        }
        else
        {
            System.out.println("Asymmetric Matrix!");
        }
        System.out.println("Thank You!");
    }
}