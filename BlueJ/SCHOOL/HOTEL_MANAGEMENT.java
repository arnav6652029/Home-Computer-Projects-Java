import java.util.*;
class HOTEL_MANAGEMENT {
    void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Hello there Hotel!");
        System.out.println("Please enter number of floors below: ");
        int a = sc.nextInt();
        System.out.println("Please enter number of rooms per floor below: ");
        int b = sc.nextInt();
        String m1[][] = new String[a][b];
        String m2[][] = new String[a][b];
        int m3[][] = new int[a][b];
        for(int h=0;h<a;h++)
        {
            for(int i=0;i<b;i++)
            {
                System.out.println("Floor Number: "+(h+1));
                System.out.println("Room Number: "+(i+1));
                System.out.println("Please enter cost of room below: ");
                m1[h][i] = sc.next();
                m2[h][i] = m1[h][i];
                m3[h][i] = 0;
            }
        }
        System.out.println("Information for Hotel Management: ");
        System.out.println("If you want to stop the program, at option between Book and Cancel, Send magical number 1234567890");
        System.out.println("The code is ready for the customers!");
        int ch = 0;
        int date, pdate, year, pyear, month, pmonth;
        pdate = 0;
        pyear= 0;
        pmonth = 0;
        while(ch!=1234567890)
        {
            ch = 0;
            int x = 0;
            int y = 0;
            int yesno = 0;
            System.out.println("Please enter date below: ");
            date = sc.nextInt();
            System.out.println("Please enter month in number below: ");
            month = sc.nextInt();
            System.out.println("Please enter year below: ");
            year = sc.nextInt();
            if(pdate==0)
            {
                pdate = date-1;
                pmonth = month;
                pyear = year;
            }
            if((date==1)&&(pmonth!=month))
            {
                pdate = 0;
            }
            while(((date<pdate)&&(pmonth==month)&&(pyear==year))||((date==pdate)&&(pmonth>month)&&(pyear==year))||((date==pdate)&&(pmonth==month)&&(pyear>year))||((date<pdate)&&(pmonth>month)&&(pyear==year))||((date<pdate)&&(pmonth==month)&&(pyear>year))||((date==pdate)&&(pmonth>month)&&(pyear>year))||((date<pdate)&&(pmonth>month)&&(pyear>year)))
            {
                System.out.println("Incorrect Details!");
                System.out.println("Please enter date below: ");
                date = sc.nextInt();
                System.out.println("Please enter month below: ");
                month = sc.nextInt();
                System.out.println("Please enter year below: ");
                year = sc.nextInt();
            }
            for(int z=date-pdate;z>0;z--)
            {
                for(int h=0;h<a;h++)
                {
                    for(int i=0;i<b;i++)
                    {
                        if(m3[h][i]!=0)
                        {
                            m3[h][i] = m3[h][i]-1;
                            m1[h][i] = "BOOKED: "+m3[h][i];
                        }
                        else if(m3[h][i]==0)
                        {
                            m1[h][i] = m2[h][i];
                        }
                    }
                }
            }
            System.out.println("Your options for the Hotel are: ");
            for(int h=0;h<a;h++)
            {
                for(int i=0;i<b;i++)
                {
                    System.out.print(m1[h][i]+" ");
                }
                System.out.println("");
            }
            System.out.println("Press 1 for Booking and 2 for Cancelling below: ");
            ch = sc.nextInt();
            if(ch==1234567890)
            {
                break;
            }
            while((ch!=1)&&(ch!=2))
            {
                System.out.println("Try Again Below. 1 for Booking and 2 for Cancelling: : ");
                ch = sc.nextInt();
            }
            System.out.println("Please enter row number below: ");
            x = sc.nextInt();
            System.out.println("Please enter column number below: ");
            y = sc.nextInt();
            if(ch==1)
            {
                if(m1[x-1][y-1]!=m2[x-1][y-1])
                {
                    System.out.println("Sorry Already Booked!");
                }
                else
                {
                    System.out.println("The cost of the room is Rs."+m1[x-1][y-1]);
                    System.out.println("Confirm booking? Press 1 for yes and 2 for no below: ");
                    yesno = sc.nextInt();
                    while((yesno!=1)&&(yesno!=2))
                    {
                        System.out.println("Try again below. 1 for Yes and 2 for No: ");
                        yesno = sc.nextInt();
                    }
                    if(yesno==1)
                    {
                        System.out.println("Sure! For how many days would you like to book? Please enter number below: ");
                        m3[x-1][y-1] = sc.nextInt();
                        m1[x-1][y-1] = "BOOKED: "+m3[x-1][y-1];
                    }
                    else
                    {
                        System.out.println("Sure! Have a nice day!");
                    }
                }
            }
            else
            {
                if(m1[x-1][y-1]==m2[x-1][y-1])
                {
                    System.out.println("Sorry Not Booked!");
                }
                else
                {
                    System.out.println("Confirm cancelling? Press 1 for yes and 2 for no below: ");
                    yesno = sc.nextInt();
                    while((yesno!=1)&&(yesno!=2))
                    {
                        System.out.println("Try again below. 1 for Yes and 2 for No: ");
                        yesno = sc.nextInt();
                    }
                    if(yesno==1)
                    {
                        m1[x-1][y-1] = m2[x-1][y-1];
                    }
                    else
                    {
                        System.out.println("Sure! Have a nice day!");
                    }
                }
            }
            pdate = date;
            pyear= year;
            pmonth = month;
        }
        System.out.println("Your sales for the Hotel are: ");
        for(int h=0;h<a;h++)
        {
            for(int i=0;i<b;i++)                {
                System.out.print(m1[h][i]+" ");
            }
            System.out.println("");
        }
        System.out.println("Thank You!");
    }
}