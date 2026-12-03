import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there and welcome to thsi program!");
        System.out.println("Here you can enter a String(word or sentence) and we shall replace all vowels with *");
        System.out.println("Please enter your String below: ");
        String sen = sc.nextLine();
        int len = sen.length();
        char ch;
        String word = "";
        for(int h=0;h<len;h++)
        {
            ch = sen.charAt(h);
            if((ch=='A')||(ch=='E')||(ch=='I')||(ch=='O')||(ch=='U')||(ch=='a')||(ch=='e')||(ch=='i')||(ch=='o')||(ch=='u'))
            {
                word = word+'*';
            }
            else
            {
                word = word+ch;
            }
        }
        System.out.println("The final String is: ");
        System.out.println(word);
    }
}