import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there and welcome to this program!");
        System.out.println("Here, you are going to have enter a Word and we will Remove all the Consecutive Repeated Letters from it!");
        System.out.println("Ready when you are! Please enter your Word below: ");
        String sen = sc.nextLine();
        sen = sen.toLowerCase()+" ";
        char ch,hc;
        int b = 0;
        String finar = "";
        String ascii = "";
        for(int h=0;h<sen.length()-1;h++)
        {
            ch = sen.charAt(h);
            hc = sen.charAt(h+1);
            if(ch!=hc)
            {
                finar = finar+ch;
                ascii = ascii+(int)ch+", ";
            }
        }
        System.out.println("Well, the Work is Done! Your Word a bit Modified is: ");
        System.out.println(finar);
        System.out.println("And their ASCII Values are: ");
        System.out.println(ascii);
        System.out.println("Thank You!");
    }
}