import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! Welcome to this program!");
        System.out.println("Here you are going to have to input your full name and we are going to tell you your intials!");
        System.out.println("Please enter your full name below: ");
        String name = sc.nextLine();
        String initials = "";
        String word = "";
        int b = 0;
        char ch;
        int len = name.length();
        for(int a=0;a<len;a++)
        {
            ch = name.charAt(a);
            word = word+ch;
            if(a==len-1)
            {
                initials = initials+word;
            }
            if(ch==' ')
            {
                b = b+1;
            }
            if(b==1)
            {
                b = 0;
                initials = initials+word.substring(0, 1)+".";
                word = "";
            }
        }
        System.out.println("Okay "+name+"!");
        System.out.println("Your initials are "+initials);
    }
}