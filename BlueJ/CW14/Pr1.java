import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String a,b;
        char ch;
        int lstr,nov;
        System.out.println("Hello there! Welcome to this program!");
        System.out.println("Please enter a string below: ");
        a = sc.nextLine();
        b = a.toUpperCase();
        lstr = a.length();
        nov = 0;
        for(int lp=0;lp<lstr;lp++)
        {
            ch = b.charAt(lp);
            if((ch=='A')||(ch=='E')||(ch=='I')||(ch=='O')||(ch=='U'))
            {
                nov = nov+1;
                System.out.println(a.charAt(lp)+" is a Vowel Character in your given String!");
            }
        }
        System.out.println("Therefore, your String has "+nov+" Vowels!");
    }
}