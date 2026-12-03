import java.util.*;
class Temparature
{
    int f1,f2,min,max;
    Temparature(int F1, int F2)
    {
        f1 = F1;
        f2 = F2;
        max = 0;
        min = 0;
    }
    void input()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter Temparature 1 in Celsius below: ");
        int c1 = sc.nextInt();
        System.out.println("Please enter Temperature 2 in Celsius below: ");
        int c2 = sc.nextInt();
        f1 = ((9*c1)/5)+32;
        f2 = ((9*c2)/5)+32;
    }
    void compute()
    {
        if(f1<f2)
        {
            min = f1;
            max = f2;
        }
        else if(f2<f1)
        {
            min = f2;
            max = f2;
        }
        else
        {
            min = f1;
            max = min;
        }
    }
    void display()
    {
        System.out.println("Hotter: "+max+"F");
        System.out.println("Colder: "+min+"F");
    }
    void main(String args[])
    {
        int f = f1;
        int F = f2;
        Temparature ob = new Temparature(f,F);
        ob.input();
        ob.compute();
        ob.display();
    }
}