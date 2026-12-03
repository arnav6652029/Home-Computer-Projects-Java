import java.util.*;
class Pr8_input
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int a,b;
        System.out.println("Enter your first number - ");
        a = sc.nextInt();
        System.out.println("Enter your second number - ");
        b = sc.nextInt();
        int s = a+b;
        System.out.println("The sum of the two numbers you gave as input is "+s);
    }
}