import java.util.*;
class Pr6
{
    void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        double a,b,c,d,e,s,av;
        System.out.println("Hello there! Welcome! In this program, you will have to input 5 numbers and I will tell you their sum and average.");
        System.out.println("Please enter your first number below");
        a = sc.nextInt();
        System.out.println("Please enter your second number below");
        b = sc.nextInt();
        System.out.println("Please enter your third number below");
        c = sc.nextInt();
        System.out.println("Please enter your fourth number below");
        d = sc.nextInt();
        System.out.println("Please enter your fifth number below");
        e = sc.nextInt();
        s = a+b+c+d+e;
        av=s/5;
        System.out.println("The sum of those numbers is "+s+" and the average is "+av);
    }
}