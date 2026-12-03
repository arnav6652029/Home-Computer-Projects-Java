import java.util.*;
class FruitJuice
{
    int pc,ps;
    double pp;
    String f,pt;
    FruitJuice()
    {
        pc = 0;
        ps = 0;
        pp = 0;
        pt = "";
        f = "";
    }
    void input()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter Product Code below: ");
        pc = sc.nextInt();
        System.out.println("Please enter Flavour below: ");
        f = sc.next();
        System.out.println("Please enter Pack Type below: ");
        pt = sc.next();
        System.out.println("Please enter Pack Size below: ");
        ps = sc.nextInt();
        System.out.println("Please enter Product Price below: ");
        pp = sc.nextInt();
    }
    void compute()
    {
        pp = pp*0.9;
    }
    void display()
    {
        System.out.println("Product Code: "+pc);
        System.out.println("Flavour: "+f);
        System.out.println("Pack Type: "+pt);
        System.out.println("Pack Size: "+ps);
        System.out.println("Product Price: "+pp);
    }
    void main(String args[])
    {
        FruitJuice ob = new FruitJuice();
        ob.input();
        ob.compute();
        ob.display();
    }
}