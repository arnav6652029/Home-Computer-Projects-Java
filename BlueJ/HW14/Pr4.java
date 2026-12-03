import java.util.*;
class Pr4
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Welcome to this program!");
        System.out.println("Here, you can enter a String(line) and we shall tell you the Longest and Shortest Word(s) in that String!");
        System.out.println("Please enter your String below(please do NOT FORGET putting puncuation at the end): ");
        String S = sc.nextLine();
        int noc = S.length();
        String w,lw,sw;
        int b = 0;
        int now = 1;
        w = "";
        lw = "";
        sw = S;
        char ch;
        for(int h=0;h<noc;h++)
        {
            ch = S.charAt(h);
            w = w+ch;
            if((ch==' ')||(ch=='!')||(ch=='.')||(ch==','))
            {
                b = b+1;
                now = now+1;
            }
            if(b==1)
            {
                w = w.substring(0, w.length()-1);
                if(w.length()>lw.length())
                {
                    lw = w;
                }
                if((w.length()<sw.length())&&(w.length()!=0))
                {
                    sw = w;
                }
                b = 0;
                w = "";
            }
        }
        String alw[] = new String[now];
        String asw[] = new String[now];
        int nolw,nosw;
        nolw = 0;
        nosw = 0;
        b = 0;
        w = "";
        for(int h=0;h<noc;h++)
        {
            ch = S.charAt(h);
            w = w+ch;
            if((ch==' ')||(ch=='!')||(ch=='.')||(ch==','))
            {
                b = b+1;
            }
            if(b==1)
            {
                w = w.substring(0, w.length()-1);
                if(w.length()==lw.length())
                {
                    alw[nolw] = w;
                    nolw = nolw+1;
                }
                if(w.length()==sw.length())
                {
                    asw[nosw] = w;
                    nosw = nosw+1;
                }
                b = 0;
                w = "";
            }
        }
        System.out.print("The Longest Word(s) is/are: ");
        for(int h=0;h<nolw;h++)
        {
            System.out.print(alw[h]+", ");
        }
        System.out.println("");
        System.out.print("The Shortest Word(s) is/are: ");
        for(int h=0;h<nosw;h++)
        {
            System.out.print(asw[h]+", ");
        }
        System.out.println("");
        System.out.println("Thank You!");
    }
}