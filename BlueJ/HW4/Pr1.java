import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        double p,r,n,a,x,y;
        int ch;
        System.out.println("Well, hello there and welcome to this program.");
        System.out.println("Here, we shall allow you to choose between two options. Both of them are listed below.");
        System.out.println("1. Recieve Amount of Receivable Maturity by giving principal, rate and time.");
        System.out.println("2. Receive Amount of Receivable Maturity by giving monthly installment, rate and time.");
        System.out.println("Choose between them by giving 1 or 2 respectively below.");
        ch = sc.nextInt();
        a = 0.0;
        switch(ch)
        {
            case 1:
                System.out.println("Hmm. I see. So please enter your prinicpal below.");
                p = sc.nextDouble();
                System.out.println("Okay. Please enter your rate of interest without symbols below.");
                r = sc.nextDouble();
                System.out.println("And finally, enter the time period in years without units below.");
                n = sc.nextDouble();
                x = 1 + (r/100);
                y = Math.pow(x,n);
                a = y*p;
                System.out.println("So, after the calculations, your Receivable Maturity Amount adds up to Rs." + a);
                break;
            case 2:
                System.out.println("Hmm. I see. So please enter your monthly installment below.");
                p = sc.nextDouble();
                System.out.println("Okay. Please enter your rate of interest without symbols below.");
                r = sc.nextDouble();
                System.out.println("And finally, enter the time period in months without units below.");
                n = sc.nextDouble();
                a = p*n+p*(n*(n+1))/2.0*r/100*1/12;
                System.out.println("So, after the calculations, your Receivable Maturity Amount adds up to Rs." + a);
                break;
            default:
                System.out.println("Please enter a valid choice next time.");
        }
    }
}