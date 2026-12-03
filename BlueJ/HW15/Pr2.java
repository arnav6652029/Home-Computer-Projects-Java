import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there and welcome to this program!");
        System.out.println("Here, you are going to have enter a Sentence with the Word 'blue' used as many times as you want!");
        System.out.println("However, it should be a Proper Statement with Proper Puncuations!");
        System.out.println("Ready when you are! Please enter your sentence below: ");
        String sen = sc.nextLine();
        String finalsen = "";
        char ch;
        int nos = 1;
        String word = "";
        for(int h=0;h<sen.length();h++)
        {
            ch = sen.charAt(h);
            if((ch!=' ')&&(ch!='!')&&(ch!='.')&&(ch!=',')&&(ch!='?'))
            {
                word = word+ch;
            }
            else
            {
                if(word.equals("blue"))
                {
                    finalsen = finalsen+"red ";
                }
                else if(word.equals("Blue"))
                {
                    finalsen = finalsen+"Red ";
                }
                else
                {
                    finalsen = finalsen+word+" ";
                }
                word = "";
            }
        }
        System.out.println("Well, the Work is Done! Your Sentence a bit Modified is: ");
        System.out.println(finalsen);
        System.out.println("Thank You!");
    }
}