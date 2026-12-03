import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int nn1,nn2,nn3,x,y,z;
        System.out.println("Well hello there! I welcome you to this program.We are about to do something cool");
        System.out.println("Here we shall input x number of numbers + y number of numbers and print all of them(together and separately!).");
        System.out.println("Please enter the value of x as per your choice below.");
        nn1 = sc.nextInt();
        System.out.println("Okay! Now please enter the value of y as per your choice below.");
        nn2 = sc.nextInt();
        int a1[] = new int[nn1];
        int a2[] = new int[nn2];
        nn3 = nn1+nn2;
        int a3[] = new int[nn3];
        x = 1;
        y = 1;
        z = 0;
        System.out.println("Now you are going to enter values for array x.");
        for (int a=0;a<nn1;a++)
        {
            System.out.println(x+". Please enter your number below.");
            x = x+1;
            a1[a] = sc.nextInt();
        }
        System.out.println("Now you are going to enter values for array y.");
        for (int c=0;c<nn2;c++)
        {
            System.out.println(y+". Please enter your number below.");
            y = y+1;
            a2[c] = sc.nextInt();
        }
        System.out.print("All the numbers you had input in x array are ");
        for (int b=0;b<nn1;b++)
        {
            System.out.print(a1[b]+", ");
        }
        System.out.println("");
        System.out.print("All the numbers you had input in y array are ");
        for (int d=0;d<nn2;d++)
        {
            System.out.print(a2[d]+", ");
        }
        System.out.println("");
        for (int e=0;e<nn1;e++)
        {
            a3[z]=a1[e];
            z = z+1;
        }
        for (int f=0;f<nn2;f++)
        {
            a3[z]=a2[f];
            z = z+1;
        }
        System.out.print("All the numbers you had input are ");
        for (int g=0;g<nn3;g++)
        {
            System.out.print(a3[g]+", ");
        }
        System.out.println("");
    }
}