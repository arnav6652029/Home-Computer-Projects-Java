import java.util.*;
class Pr1
{
    void main (System args[])
    {
        Scanner sc = new Scanner(System.in);
        int n,f,l,s;
        System.out.println("Hello and welcome to this program where you have to enter a two-digit number and I will tell you the sum of the first and last digits.");;
        System.out.println("Please enter your number below.");
        n = sc.nextInt();
        l = n%10;
        f = n/10;
        s = l+f;
        System.out.println("Well, the first digit is " + f + " and the last digit is " + l + ". So the sum is " + s + "!" );
    }
}