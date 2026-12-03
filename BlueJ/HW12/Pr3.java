import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Pr3 ob = new Pr3();
        System.out.println("Hello there and welcome to this program! Here, ! means factorial!");
        System.out.println("We are going to give you the value of n!/(m!*(n-m)!)");
        System.out.println("Please enter the value of n as per your choice below!");
        int n = sc.nextInt();
        System.out.println("Please enter the value of m as per your choice below!");
        int  m = sc.nextInt();
        int fn = ob.factorial(n);
        int fm = ob.factorial(m);
        int fnm = ob.factorial(n-m);
        double s = fn/(fm*(fnm));
        System.out.println("The answer is "+s+"!");
    }
    int factorial(int n)
    {
        int z = 1;
        for (int a=1;a<=n;a++)
        {
            z = z*a;
        }
        return z;
    }
}