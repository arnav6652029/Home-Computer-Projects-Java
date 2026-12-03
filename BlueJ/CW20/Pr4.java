import java.util.*;
class Pr4
{
    void mian(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! You can enter n*n number of numbers!");
        System.out.println("Please enter the value of n below: ");
        int s = sc.nextInt();
        int nn = s*s;
        int m[][] = new int[s][s];
        int no = 1;
        for(int h=0;h<s;h++)
        {
            for(int i=0;i<s;i++)
            {
                System.out.println(no+". Please enter your number below: ");
                no = no+1;
                m[h][i] = sc.nextInt();
            }
        }
        System.out.println("All the numbers you had input are: ");
        for(int h=0;h<s;h++)
        {
            for(int i=0;i<s;i++)
            {
                System.out.print(m[h][i]+", ");
            }
            System.out.println("");
        }
        int max,nmax;
        int min,nmin;
        int shmax,simin;
        max = 0;
        shmax = 0;
        simin = 0;
        int counter = 0;
        for(int h=0;h<s;h++)
        {
            min = m[h][0];
            max = m[0][h];
            simin = 0;
            for(int i=0;i<s;i++)
            {
                if(m[h][i]<min)
                {
                    min = m[h][i];
                    simin = i;
                }
            }
            for(int j=0;j<s;j++)
            {
                if(m[j][simin]>max)
                {
                    max = m[j][simin];
                    shmax = j;
                }
            }
            if(max==min)
            {
                counter = 1;
                break;
            }
        }
        System.out.println("The job is finally done.");
        if(counter==0)
        {
            System.out.println("No saddle Found");
        }
        else if(counter==1)
        {
            System.out.println("Saddle: "+max);
            System.out.println("Position: "+shmax+", "+simin);
        }
        System.out.println("Thank You!");
    }
}