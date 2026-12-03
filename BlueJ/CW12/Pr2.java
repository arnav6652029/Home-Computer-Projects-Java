import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Pr2 ob = new Pr2();
        System.out.println("Hello there and welcome to this program. There are three functions as listed below:");
        System.out.println("1. Sum and Product of Factors");
        System.out.println("2. HCF and LCM");
        System.out.println("3. Sum of Cubes");
        System.out.println("These are three options. Select and input one of them. Enter the number(1, 2, or 3) below");
        int ch = sc.nextInt();
        switch(ch)
        {
            case 1:
                System.out.println("You have selected option 1. Please enter the value of the number below.");
                int n = sc.nextInt();
                ob.cal(n);
                break;
            case 2:
                System.out.println("You have entered option 2. Please enter first value below.");
                int a = sc.nextInt();
                System.out.println("Please enter second value below.");
                int b = sc.nextInt();
                ob.cal(a,b);
                break;
            case 3:
                System.out.println("You have entered option 3. Please enter first value as per your choice below.");
                int n1 = sc.nextInt();
                System.out.println("Please enter second value below.");
                int n2 = sc.nextInt();
                System.out.println("Please enter third value as per your choice below.");
                int n3 = sc.nextInt();
                int cube = ob.cal(n1,n2,n3);
                System.out.println("The sum of the cubes of the numbers you had input is "+cube+"!");
                break;
            default:
                System.out.println("You have entered an incorrect option. Please try again later.");
        }
    }
    void cal(int n)
    {
        int s = 0;
        int p = 1;
        for (int a=1;a<=n;a++)
        {
            if (n%a==0)
            {
                s = s+a;
                p = p*a;
            }
        }
        System.out.println("The sum of the factors of the number you had input is "+s+" and the product is "+p+"!");
    }
    void cal(int a, int b)
    {
        int hcf = 0;
        for (int z=1;z<=a;z++)
        {
            if (a%z==0 && b%z==0)
            {
                hcf = z;
            }
        }
        int lcm = (a*b)/hcf;
        System.out.println("HCF of the numbers you had input is "+hcf+" and lcm is "+lcm+"!");
    }
    int cal(int n1,int n2,int n3)
    {
        int cube = (n1*n1*n1)+(n2*n2*n2)+(n3*n3*n3);
        return cube;
    }
}