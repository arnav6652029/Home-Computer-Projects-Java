import java.util.*;
class Pr4
{
    void main(System args[])
    {
        Scanner sc = new Scanner(System.in);
        int p,r,t,si,amt;
        System.out.println("Hello  there and welcome to this simple interest finding program! Please enter the principal here.");
        p = sc.nextInt();
        System.out.println("Now, please enter the rate here(without the % sign please).");
        r = sc.nextInt();
        System.out.println("Okay! Please enter the time now.");
        t = sc.nextInt();
        si = (p*r*t)/100;
        amt = si+p;
        System.out.println("Well, the Simple Interest for those accounts is Rs." + si);
        System.out.println("And the Amount for that SI with that principal is Rs." + amt);
    }
}