import java.util.*;
class Pr5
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
        int max = m[0][0];
        int rmax,cmax;
        rmax = 0;
        cmax = 0;
        int min = m[0][0];
        int rmin,cmin;
        rmin = 0;
        cmin = 0;
        for(int h=0;h<nn;h++)
        {
            for(int i=0;i<nn;i++)
            {
                if(m[h][i]>max)
                {
                    max = m[h][i];
                    rmax = h;
                    cmax = i;
                }
                if(m[h][i]<min)
                {
                    min = m[h][i];
                    rmin = h;
                    cmin = i;
                }
            }
        }
        System.out.println("Max: "+max);
        System.out.println("Position: "+rmax+", "+cmax);
        System.out.println("Min: "+min);
        System.out.println("Position: "+rmin+", "+cmin);
        System.out.println("Thank You!");
    }
}