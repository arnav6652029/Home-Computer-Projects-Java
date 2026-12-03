import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Welcome to this program!");
        System.out.println("Here you can enter a String(or line) and we are going reverse it!");
        System.out.println("Example: Input - Today is Sunday");
        System.out.println("         Output - Sunday is Today");
        System.out.println("Please enter your String below: ");
        String sen = sc.nextLine();
        sen = sen+" ";
        int len = sen.length();
        int now = 1;
        char hc;
        for(int x = 0;x<len;x++)
        {
            hc = sen.charAt(x);
            if(hc==' ')
            {
                now = now+1;
            }
        }
        String word[] = new String[now];
        String rword[] = new String[now];
        String tword = "";
        char ch;
        int b = 0;
        int c = 0;
        for(int a=0;a<len;a++)
        {
            ch = sen.charAt(a);
            tword = tword+ch;
            if(a==len-1)
            {
                word[c] = tword;
                b = 0;
                c = c+1;
                tword = "";
            }
            if(ch==' ')
            {
                b = b+1;
            }
            if(b==1)
            {
                word[c] = tword;
                b = 0;
                c =c+1;
                tword = "";
            }
        }
        String fsen = "";
        int y = now-1;
        for(int z = 0;z<now;z++)
        {
            rword[z] = word[y];
            y = y-1;
        }
        for(int h=0;h<now;h++)
        {
            fsen = fsen+rword[h];
        }
        System.out.println("Input - "+sen);
        System.out.println("Output - "+fsen);
    }
}