import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Well, hello there and welcome to this program.");
        System.out.println("Here we shall input many numbers and then input a special number which we will check has been input or not.");
        System.out.println("Please enter the number of numbers you would like to input below.");
        int nn = sc.nextInt();
        int a[] = new int[nn];
        int y = 0;
        boolean x=true;
        for (int c=0;c<nn;c++)
        {
            System.out.println((c+1)+". Please enter you number below.");
            a[c] = sc.nextInt();
        }
        System.out.print("The numbers you had input are ");
        for (int e=0;e<nn;e++)
        {
            System.out.print(a[e]+", ");
        }
        System.out.println("");
        System.out.println("And now, please enter the special number!");
        int z = sc.nextInt();
        for (int f=0;f<nn;f++)
        {
            if (z==a[f])
            {
                x=false;
                break;
            }
        }
        if (x==true)
        {
            System.out.println("I cannot seem to find "+z+". You had not input it!");
        }
        else
        {
            System.out.println(z+" was repeated! I caught you!");
        }
    }
}