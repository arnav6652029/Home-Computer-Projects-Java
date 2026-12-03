import java.util.*;
class Pr2
{
    void main(String args [])
    {
        Scanner sc =  new Scanner(System.in);
        int b,nb,s,ns,c;
        System.out.println("Hello there and welcome to this free bill making program! Please enter the cost of 1 bag you purchased.");
        b = sc.nextInt();
        System.out.println("Now, please tell me the number of those bags you purchased.");
        nb = sc.nextInt();
        System.out.println("Okay! Please enter the cost of 1 shoe you purchased.");
        s = sc.nextInt();
        System.out.println("Now, please tell me the number of those shoes you purchased.");
        ns = sc.nextInt();
        c = (b*nb)+(s*ns);
        System.out.println("So, after the billing, the total cost adds up to Rs." + c);
    }
}