import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Welcome to this program!");
        System.out.println("Here, you can enter a String and we shall tell you the Frequency(No. Of Times) of every vowel!");
        System.out.println("Please enter your String below:");
        String S = sc.nextLine();
        String SA = S.toUpperCase();
        int a,e,i,o,u;
        a = 0;
        e = 0;
        i = 0;
        o = 0;
        u = 0;
        char ch;
        int noc = S.length();
        for(int t=0;t<noc;t++)
        {
            ch = SA.charAt(t);
            if(ch=='A')
            {
                a = a+1;
            }
            else if(ch=='E')
            {
                e = e+1;
            }
            else if(ch=='I')
            {
                i = i+1;
            }
            else if(ch=='O')
            {
                o = o+1;
            }
            else if(ch=='U')
            {
                u = u+1;
            }
        }
        System.out.println("The Frequency of Vowels in you String are listed below: ");
        System.out.println("'A'(or 'a'): "+a);
        System.out.println("'E'(or 'e'): "+e);
        System.out.println("'I'(or 'i'): "+i);
        System.out.println("'O'(or 'o'): "+o);
        System.out.println("'U'(or 'u'): "+u);
        System.out.println("Thank You!");
    }
}