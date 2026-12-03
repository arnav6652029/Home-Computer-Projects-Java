class Pr6
{
    void main(String args[])
    {
        double p,r,t,si,amt;
        p = 5000;
        r = 10;
        t = 2;
        si = (p*r*t)/100;
        amt = p+si;
        System.out.println("The Simple Interest on Principal Rs.5000 and Rate 10% with Time as 2 years is Rs."+si);
        System.out.println("The amount with the same Principal, Rate and Time is Rs."+amt);
    }
}