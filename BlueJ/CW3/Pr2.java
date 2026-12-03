import java.util.*;
class Pr2
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        double bs,da,hra,pf,gs,ns,ags;
        System.out.println("Hello there! Welcome to Salary Calculator. In this program, we will calculate the following for you:");
        System.out.println("1. Dearness Allowance");
        System.out.println("2. House Rent Allowance");
        System.out.println("3. Provident Fund");
        System.out.println("4. Monthly Gross Salary");
        System.out.println("5. Monthly Net Salary");
        System.out.println("6. Annual Gross Salary");
        System.out.println("We will also tell you wether you are a legal Income Taxt Payer or not.");
        System.out.println("For all of these complex calculations, you just have to enter your Basic Salary(without currency)"); 
        System.out.println("below in the input box.");
        bs = sc.nextDouble();
        da = 0.1*bs;
        hra = 0.4*bs;
        pf = 0.12*bs;
        gs = bs+da+hra;
        ns = gs-pf;
        ags = gs*12;
        System.out.println("Your numbers are as follows:");
        System.out.println("1. Dearness Allowance = "+da);
        System.out.println("2. House Rent Allowance = "+hra);
        System.out.println("3. Provident Fund = "+pf);
        System.out.println("4. Monthly Gross Salary = "+gs);
        System.out.println("5. Monthly Net Salary = "+ns);
        System.out.println("6. Annual Gross Salary = "+ags);
        if (ags>150000)
        {
            System.out.println("And by the way, I would also like to state that due to your salary being more than 1,50,000;");
            System.out.println("you are legally needed to pay income tax!");
        }
        else
        {
            System.out.println("And by the way, I would also like to state that due to your salary being less than 1,50,000;"); 
            System.out.println("you are not legally needed to pay income tax!");
        }
        
    }
}