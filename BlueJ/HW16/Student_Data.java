import java.util.*;
class Student_Data
{
    String name;
    int age,m1,m2,m3,max;
    double average;
    Student_Data(String n, int a, int M1,int M2,int M3)
    {
        name = n;
        age = a;
        m1 = M1;
        m2 = M2;
        m3 = M3;
        max = 0;
        average = 0.0;
    }
    void compute()
    {
        if((m1>m2)&&(m1>m3))
        {
            max = m1;
        }
        else if((m1<m2)&&(m2>m3))
        {
            max = m2;
        }
        else if((m3>m2)&&(m3>m1))
        {
            max = m3;
        }
        else
        {
            if(m1==m2)
            {
                max = m1;
            }
            else if(m2==m3)
            {
                max = m2;
            }
            else if(m3==m1)
            {
                max = m3;
            }
        }
        average = (m1+m2+m3)/3;
    }
    void display()
    {
        System.out.println("The following is data for Student "+name+" who is "+age+" years old: ");
        System.out.println("He scored "+m1+" marks in Subject_1!");
        System.out.println("He scored "+m2+" marks in Subject_2!");
        System.out.println("He scored "+m3+" marks in Subject_3!");
        System.out.println("Maximum marks he obtained was "+max+"!");
        System.out.println("His Average was "+average+"!");
    }
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter your name below: ");
        String nm = sc.nextLine();
        System.out.println("Please enter your age below: ");
        int ae = sc.nextInt();
        System.out.println("Please enter your marks in Subject_1 below: ");
        int m11 = sc.nextInt();
        System.out.println("Please enter your marks in Subject_2 below: ");
        int m22 = sc.nextInt();
        System.out.println("Please enter your marks in Subject_3 below: ");
        int m33 = sc.nextInt();
        Student_Data ob = new Student_Data(nm,ae,m11,m22,m33);
        ob.compute();
        ob.display();
    }
}