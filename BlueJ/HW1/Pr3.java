import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int s,a;
        System.out.println("Hello there! This is a program for finding the area of a square. Please enter the length of the square (without units please).");
        s = sc.nextInt();
        a = s*s;
        System.out.println("Well the area of that square is definetly "+ a + " unit squared");
    }
}