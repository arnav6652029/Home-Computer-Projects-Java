import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there and welcome to this program!");
        System.out.println("Here, you are going to have enter a Word and we will Remove all the Repeated Letters from it!");
        System.out.println("Ready when you are! Please enter your Word below: ");
        String sen = sc.nextLine();
        sen = " "+sen.toLowerCase();
        String finalsen = "";
        String fas = "";
        int a = 0;
        char ch,hc;
        int b = 0;
        char ar[] = new char[sen.length()];
        char finar[] = new char[sen.length()];
        int ascii[] = new int[sen.length()];
        for(int h=0;h<sen.length();h++)
        {
            ch = sen.charAt(h);
            ar[h] = ch;
        }
        for(int h=0;h<sen.length();h++)
        {
            ch = ar[h];
            for(int i=1;i<h;i++)
            {
                hc = ar[i];
                if(ch==hc)
                {
                    b = b+1;;
                }
            }
            if(b==0)
            {
                finar[a] = ch;
                ascii[a] = (int)ch;
                a = a+1;
            }
            else
            {
                b=0;
            }
        }
        for(int h=1;h<a;h++)
        {
            ch = finar[h];
            fas = fas+ascii[h]+", ";
            finalsen = finalsen+ch;
        }
        System.out.println("Well, the Work is Done! Your Word a bit Modified is: ");
        System.out.println(finalsen);
        System.out.println("And their ASCII Values are: ");
        System.out.println(fas);
        System.out.println("Thank You!");
    }
}