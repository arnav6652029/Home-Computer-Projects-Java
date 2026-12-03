import java.util.*;
class Employee_Sal
{
    String name,empno;
    int basic;
    double da,hra,pf,gs,net;
    Employee_Sal(String n,String en,int bs)
    {
        name = n;
        empno = en;
        basic = bs;
    }
    void compute()
    {
        da = basic*0.3;
        hra = basic*0.15;
        pf = basic*0.12;
        gs = da+hra+pf;
        net = gs-pf;
    }
    void display()
    {
        System.out.println("Name: "+name);
        System.out.println("Employee Number: "+empno);
        System.out.println("Gross Salary: Rs."+gs);
        System.out.println("Net Salary: Rs."+ net);
    }
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String naam, emkano;
        int bassal;
        System.out.println("Please enter Employee Name below: ");
        naam = sc.nextLine();
        System.out.println("Please enter Employee Number below: ");
        emkano = sc.nextLine();
        System.out.println("Please enter Employee Basic Salary below: ");
        bassal = sc.nextInt();
        System.out.println("Thak You!");
        Employee_Sal ob = new Employee_Sal(naam,emkano,bassal);
        ob.compute();
        ob.display();
        System.out.println("Thank You!");
    }
}