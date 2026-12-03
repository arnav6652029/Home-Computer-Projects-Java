import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int c,f;
        System.out.println("Hello there! Welcome to this free Celsius to Farenheit Converter Program! Please enter your data which is to be converted into Farenheit in Celsius.");
        c = sc.nextInt();
        f = (c/5)*(9)+32;
        System.out.println("Well, "+ c + " Degrees Celsius is equal to " + f + " Degrees Farenheit!");
    }
}