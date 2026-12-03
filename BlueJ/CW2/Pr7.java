import java.util.*;
class Pr7
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        double p,lp;
        int cp,sp;
        System.out.println("Welcome to this program where we calculate the Loss and Loss %/ Profit and Profit % for you.");
        System.out.println("Please enter the cost at which you bought the article(s) below");
        cp = sc.nextInt();
        System.out.println("And please enter the cost at which you sold that/those below.");
        sp = sc.nextInt();
        if (sp>cp)
        {
            p = sp-cp;
            lp = (p/cp)*100;
            System.out.println("You made a profit of Rs." + p + " and a profit % of " + lp + "%");
        }
        else if (cp>sp)
        {
            p = cp-sp;
            lp = (p/cp)*100;
            System.out.println("You made a loss of Rs." + p + " and a loss % of " + lp + "%");
        }
        else
        {
            System.out.println("You made no profit and no loss");
        }
    }
}