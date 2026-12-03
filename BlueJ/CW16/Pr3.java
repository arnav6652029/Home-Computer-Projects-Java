import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there! And welcome to this program!");
        System.out.println("So, what is your favourite country! Please tell us below: ");
        String country = sc.nextLine();
        System.out.println(country+"! I see. So let's check your general knowledge, shall we?");
        System.out.println("All Right! So, I am going to ask you for Ten States and their respective Capitals! You first have to do that!");
        System.out.println("Ready, Okay!");
        String state,capital;
        String as[] = new String[10];
        String ac[] = new String[10];
        for(int h=0;h<10;h++)
        {
            System.out.println((h+1)+". Please enter your State below: ");
            state = sc.nextLine();
            System.out.println("All Right! Now enter it's Capital below: ");
            capital = sc.nextLine();
            as[h] = state;
            ac[h] = capital;
        }
        System.out.println("Okay! You have successfully passed!");
        System.out.println("Now, let's play a game!");
        System.out.println("You enter Two States(may be random, may not be random). I will tell you whether they are present on your list or not!");
        System.out.println("If they are, I will also tell you their supposed Capital, that you entered.");
        System.out.println("Got it!");
        int a = 0;
        int b = 0;;
        for(int h=0;h<2;h++)
        {
            System.out.println("Your turn. Name a State below: ");
            state = sc.nextLine();
            for(int i=0;i<10;i++)
            {
                if(state.equals(as[i]))
                {
                    a = a+1;
                    b = i;
                }
            }
            if(a!=0)
            {
                System.out.println(state+" was there! And it's capital is "+ac[b]);
                a = 0;
                b = 0;
            }
            if(a==0)
            {
                System.out.println(state+" was not present!");
            }
        }
    }
}