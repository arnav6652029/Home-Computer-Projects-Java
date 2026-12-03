import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Welcome to this program!");
        System.out.println("Here you can enter a String(or line) and we are going to form a new word with the first letter of each word in your sentence!");
        System.out.println("Please enter your String below: ");
        String sen = sc.nextLine();
        int len = sen.length();
        String word = "";
        char ch;
        int b = 0;
        for(int a=0;a<len;a++)
        {
            ch = sen.charAt(a);
            if(a==0)
            {
                word = word+ch;
                word = word.toUpperCase();
            }
            if(b==1)
            {
                word = word+ch;
                b = 0;
            }
            if(ch==' ')
            {
                b = b+1;
            }
        }
        System.out.println("The Magical Word is "+word+"!");
    }
}