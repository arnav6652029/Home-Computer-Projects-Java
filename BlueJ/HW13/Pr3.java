import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Welcome to this program!");
        System.out.println("Here, you can enter a String and we shall tell you the No. Of Words and Sentences!");
        System.out.println("Please enter your String below:");
        String S = sc.nextLine();
        String SA = S.toUpperCase();
        int w,s;
        w = 1;
        s = 0;
        char ch;
        int noc = S.length();
        for(int t=0;t<noc;t++)
        {
            ch = SA.charAt(t);
            if(ch==' ')
            {
                w = w+1;
            }
            else if(ch=='.')
            {
                s = s+1;
            }
        }
        System.out.println("The Frequency of Words and Sentences in you String are listed below: ");
        System.out.println("Words: "+w);
        System.out.println("Sentences: "+s);
        System.out.println("Thank You!");
    }
}