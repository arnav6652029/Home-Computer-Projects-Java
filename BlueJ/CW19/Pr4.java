import java.util.*;
class Pr4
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
        int rd,ld;
        rd = 0;
        ld = 0;
        for(int h=0;h<nn;h++)
        {
            for(int i=0;i<nn;i++)
            {
                if(i==h)
                {
                    rd = rd+m[h][i];
                }
            }
        }
        int abcd = 0;
        for(int h=nn-1;h>=0;h--)
        {
            ld = ld+m[h][abcd];
            abcd = abcd+1;
        }
        System.out.println("Right Diagonal: "+rd);
        System.out.println("Left Diagonal: "+ ld);
        System.out.println("Thank You!");
    }
}