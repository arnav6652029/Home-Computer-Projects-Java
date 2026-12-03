import java.util.*;
class Pr7
{
    void main (String args[])
    {
        Scanner sc = new Scanner(System.in);
        int m;
        System.out.println("Student, this is the moment of truth. Enter your marks below.");
        m = sc.nextInt();
        if (m>=40)
        {
            System.out.println("Congratulations Student, you passed!");
        }
        else
        {
            System.out.println("No worries Student. You failed. Better luck next time, study harder!");
        }
    }
}