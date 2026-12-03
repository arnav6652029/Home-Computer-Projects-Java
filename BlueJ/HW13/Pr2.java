import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Welcome to this program!");
        System.out.println("Here, you can enter a Word and we shall tell you whether it is Palindromic or Not!");
        System.out.println("Please enter your Word below:");
        String S = sc.nextLine();
        String SA = S.toUpperCase();
        String pal = "";
        char ch;
        int noc = S.length();
        for(int ab=noc-1;ab>=0;ab--)
        {
            ch = SA.charAt(ab);
            pal = pal+ch;
        }
        if(pal.equals(SA))
        {
            System.out.println(S+" is Palindromic!");
        }
        else
        {
            System.out.println("You cannot fool me! "+S+" is not Palindromic!");
        }
        System.out.println("Thank You!");
    }
}