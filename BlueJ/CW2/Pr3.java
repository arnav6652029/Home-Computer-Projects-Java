import java.util.*;
class Pr3
{
    void main(System args[])
    {
        Scanner sc = new Scanner(System.in);
        int a,b;
        System.out.println("Hello there! Welcome to this program! In this program we are going to play a game!");
        System.out.println("You have to confuse me. So, you enter two numbers and force me to get confused.");
        System.out.println("What is your first number? Please enter below.");
        a = sc.nextInt();
        System.out.println("Okay! What is your second number then? Please enter below.");
        b = sc.nextInt();
        a = a+b;
        b = a-b;
        a = a-b;
        System.out.println("So your first number is " + b + " and your second number is " + a + ". Now, I will get confused, I think.");
        System.out.println("Okay. I have thought about it. Was your first number " + a + " and your second number " + b + "?");
    }
}