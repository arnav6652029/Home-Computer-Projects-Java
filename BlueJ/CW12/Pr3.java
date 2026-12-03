import java.util.*;
class Pr3
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Pr3 ob = new Pr3();
        System.out.println("Hello there and welcome to this program. You have input the values of s,l,b,r,he and ba.");
        System.out.println("The stand for Side(Square), Length and Breadth(Rectangle), Radius(Circle) and Height and Base(Triangel)!");
        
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