import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Welcome to this program!");
        System.out.println("Here, you can enter a String and we shall tell you the Longest and Shortest Word in that String!");
        System.out.println("Please enter your String below: ");
        String S = sc.nextLine();
        S = S;
        int noc = S.length();
        String w,lw,sw;
        w = "";
        lw = "";
        sw = S;
        char ch;
        for(int i=0;i<noc-1;i++)
        {
            ch = S.charAt(i);
            if((ch!=' ')&&(ch!='.')&&(ch!=',')&&(ch!='!'))
            {
                w = w+ch;
            }
            else
            {
                if(w.length()<sw.length())
                {
                    sw = w;
                    System.out.println(sw);
                }
                if(w.length()>lw.length())
                {
                    lw = w;
                }
                w = "";
            }
        }
        System.out.println("Well, the work is done!");
        System.out.println("The Longest Word is "+lw+" because it has "+lw.length()+" letters!");
        System.out.println("And the Shortest Word is "+sw+" because it has "+sw.length()+" letters!");
        System.out.println("Thank You!");
    }
}