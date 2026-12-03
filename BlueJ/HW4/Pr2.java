import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        double n,a,x;
        int ch;
        System.out.println("Well, hello there and welcome to this program.");
        System.out.println("Here, we shall allow you to choose between four options. All four of them are listed below.");
        System.out.println("1. Absolute Value of a Number given by you.");
        System.out.println("2. Square Root of a Number given by you.");
        System.out.println("3. Cube Root of a number given by you.");
        System.out.println("4. A Random Number between 0 and 1.");
        System.out.println("Choose between them by giving 1,2,3 or 4 respectively below.");
        ch = sc.nextInt();
        a = 0.0;
        switch(ch)
        {
            case 1:
                System.out.println("Please enter your number below.");
                n = sc.nextDouble();
                x = n*n;
                a = Math.sqrt(x);
                System.out.println("Your answer is " + a);
                break;
            case 2:
                System.out.println("Please enter your number below.");
                n = sc.nextDouble();
                a = Math.sqrt(n);
                System.out.println("Your answer is " + a);
                break;
            case 3:
                System.out.println("Please enter your number below.");
                n = sc.nextDouble();
                a = Math.cbrt(n);
                System.out.println("Your answer is " + a);
                break;
            case 4:
                a = Math.random();
                System.out.println("Your answer is " + a);
                break;
            default:
                System.out.println("Please enter a valid choice next time.");
        }
    }
}