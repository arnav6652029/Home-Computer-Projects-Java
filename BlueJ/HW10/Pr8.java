import java.util.*;
class Pr8{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there and welcome to this program. He we shall tell you whether your number is Automorphic or not.");
        System.out.println("Please enter your number below.");
        int n = sc.nextInt();
        int sn = n*n;
        int p = n;
        int a;
        int b,c;
        a = 0;
        while (p!=0)
        {
            p = p/10;
            a = a+1;
        }
        b = (int)Math.pow(10,a);
        c = sn%b;
        if (c==n)
        {
            System.out.println(n+" is an Automorphic number!");
        }
        else{
            System.out.println(n+" is not an Automorphic number!");
        }
    }
}