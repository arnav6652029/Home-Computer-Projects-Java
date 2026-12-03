import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Welcome to this Program!");
        System.out.println("Here, you can enter a non-Palindromic word and we shall make it Palindromic!");
        System.out.println("Please enter a word of your choice below: ");
        String word = sc.nextLine();
        int a = word.length();
        char ch;
        String finalword = word;;
        for(int h=0;h<word.length();h++)
        {
            a = a-1;
            ch = word.charAt(a);
            finalword = finalword+ch;
        }
        System.out.println("Your Magical Word is: "+finalword+"!");
    }
}