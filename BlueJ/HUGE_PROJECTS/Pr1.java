import java.util.*;
class Pr1
{
    void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Pr1 ob = new Pr1();
        System.out.println("Please enter for how many days will your cinema run for: ");
        int run = sc.nextInt();
        int TOTAL = 0;
        int INOX[] = new int[run];
        for(int z=0;z<run;z++)
        {
            INOX[z] = ob.totalize();
        }
        System.out.println("Your daily sales are: ");
        for(int z=0;z<run;z++)
        {
            System.out.println("Day "+(z+1)+": "+INOX[z]);
            TOTAL = TOTAL+INOX[z];
        }
        System.out.println("Congratulations! Your sales are: "+TOTAL);
    }
    int totalize()
    {
        Scanner sc = new Scanner(System.in);
        String ar[] = new String[3];
        System.out.println("Please enter your first movie choice: ");
        ar[0] = sc.nextLine();
        System.out.println("Please enter your second movie choice: ");
        ar[1] = sc.nextLine();
        System.out.println("Please enter your third movie choice: ");
        ar[2] = sc.nextLine();
        String t[] = new String[3];
        System.out.println("Please enter your first time slot choice: ");
        t[0] = sc.nextLine();
        System.out.println("Please enter your second time slot choice: ");
        t[1] = sc.nextLine();
        System.out.println("Please enter your third time slot choice: ");
        t[2] = sc.nextLine();
        int total = 0;
        System.out.println("Please enter total number of rows: ");
        int a = sc.nextInt();
        System.out.println("Please enter number of seats per row: ");
        int b = sc.nextInt();
        String m1[][] = new String[a][b];
        String m2[][] = new String[a][b];
        String m3[][] = new String[a][b];
        String m4[][] = new String[a][b];
        String m5[][] = new String[a][b];
        String m6[][] = new String[a][b];
        String m7[][] = new String[a][b];
        String m8[][] = new String[a][b];
        String m9[][] = new String[a][b];
        System.out.println("Please enter how many rows are in your 'front' section: ");
        int front = sc.nextInt();
        System.out.println("Now, please tell us their cost: ");
        String cfront = sc.next();
        System.out.println("Please enter how many rows are in your 'middle' section: ");
        int middle = sc.nextInt();
        System.out.println("Now, please tell us their cost: ");
        String cmiddle = sc.next();
        System.out.println("Please enter how many rows are in your 'back' section: ");
        int back = sc.nextInt();
        System.out.println("Now, please tell us their cost: ");
        String cback = sc.next();
        while((front+middle+back)!=a)
        {
            System.out.println("Invalid Inputs!");
            System.out.println("Enter number of rows in 'front' section: ");
            front = sc.nextInt();
            System.out.println("Enter number of rows in 'middle' section: ");
            middle = sc.nextInt();
            System.out.println("Enter number of rows in 'back' section: ");
            back = sc.nextInt();
        }
        for(int h=0;h<a;h++)
        {
            for(int i=0;i<b;i++)
            {
                if(h<front)
                {
                    m1[h][i] = cfront;
                    m2[h][i] = cfront;
                    m3[h][i] = cfront;
                    m4[h][i] = cfront;
                    m5[h][i] = cfront;
                    m6[h][i] = cfront;
                    m7[h][i] = cfront;
                    m8[h][i] = cfront;
                    m9[h][i] = cfront;
                }
                else if(h<a-back)
                {
                    m1[h][i] = cmiddle;
                    m2[h][i] = cmiddle;
                    m3[h][i] = cmiddle;
                    m4[h][i] = cmiddle;
                    m5[h][i] = cmiddle;
                    m6[h][i] = cmiddle;
                    m7[h][i] = cmiddle;
                    m8[h][i] = cmiddle;
                    m9[h][i] = cmiddle;
                }
                else
                {
                    m1[h][i] = cback;
                    m2[h][i] = cback;
                    m3[h][i] = cback;
                    m4[h][i] = cback;
                    m5[h][i] = cback;
                    m6[h][i] = cback;
                    m7[h][i] = cback;
                    m8[h][i] = cback;
                    m9[h][i] = cback;
                }
            }
        }
        System.out.println("Final Hall: ");
        for(int h=0;h<a;h++)
        {
            for(int i=0;i<b;i++)
            {
                System.out.print(m1[h][i]+", ");
            }
            System.out.println("");
        }
        int c1 = a*b;
        int c2 = a*b;
        int c3 = a*b;
        int c4 = a*b;
        int c5 = a*b;
        int c6 = a*b;
        int c7 = a*b;
        int c8 = a*b;
        int c9 = a*b;
        System.out.println("At the end of the day, send magical number 1234567890!");
        System.out.println("Now, the code is ready for the customers!");
        while(true)
        {
            System.out.println("If possible, send magical number: ");
            long mn = sc.nextLong();
            if(mn==1234567890)
            {
                System.out.println("Total Sale: "+total);
                break;
            }
            int ctotal = 0;
            System.out.println("Month: ");
            String month = sc.next();
            month = month.toLowerCase();
            System.out.println("Date: ");
            int date = sc.nextInt();
            if((month.equals("january"))||(month.equals("march"))||(month.equals("may"))||(month.equals("july"))||(month.equals("august"))||(month.equals("october"))||(month.equals("december")))
            {
                while(date>31)
                {
                    System.out.println("Please enter correct date: ");
                    date = sc.nextInt();
                }
            }
            else if((month.equals("april"))||(month.equals("june"))||(month.equals("september"))||(month.equals("november")))
            {
                while(date>30)
                {
                    System.out.println("Please enter correct date: ");
                    date = sc.nextInt();
                }
            }
            else if(month.equals("february"))
            {
                while((date>29))
                {
                    System.out.println("Please enter correct date: ");
                    date = sc.nextInt();
                }
            }
            else
            {
                System.out.println("Invalid Input!");
                continue;
            }
            System.out.println("Your choice for movies are: ");
            for(int z=0;z<3;z++)
            {
                System.out.println((z+1)+". "+ar[z]);
            }
            System.out.println("Enter choice(number): ");
            int mch = sc.nextInt();
            while(mch>3)
            {
                System.out.println("Enter correct value: ");
                mch = sc.nextInt();
            }
            mch = mch-1;
            System.out.println("Your choice for show timings are: ");
            for(int z=0;z<3;z++)
            {
                System.out.println((z+1)+". "+t[z]);
            }
            System.out.println("Enter choice(number): ");
            int tch = sc.nextInt();
            while(tch>3)
            {
                System.out.println("Enter correct value: ");
                tch = sc.nextInt();
            }
            tch = tch-1;
            if(mch==0)
            {
                if(tch==0)
                {
                    if(c1==0)
                    {
                        System.out.println("Sorry! We are FULL HOUSE!");
                        continue;
                    }
                    System.out.println("Total Seats left: "+c1);
                    System.out.println("Your ticket options are: ");
                    for(int h=0;h<a;h++)
                    {
                        for(int i=0;i<b;i++)
                        {
                            System.out.print(m1[h][i]+", ");
                        }
                        System.out.println("");
                    }
                    System.out.println("(please note the screen will be on top)");
                    System.out.println("Please enter the number of tickets you would like to buy: ");
                    int not = sc.nextInt();
                    while(not>c1)
                    {
                        System.out.println("Enter correct value! It should be the capacity of the hall!");
                        not = sc.nextInt();
                    }
                    c1 = c1-not;
                    for(int h=0;h<not;h++)
                    {
                        System.out.println("You are booking your number "+(h+1)+" seat!");
                        System.out.println("Please enter the row(with 1 being the closes to the screen): ");
                        int row = sc.nextInt();
                        while(row>a)
                        {
                            System.out.println("Please enter correct value!");
                            row = sc.nextInt();
                        }
                        System.out.println("Please enter the seat number(with 1 being the one in the left): ");
                        int column = sc.nextInt();
                        while(column>b)
                        {
                            System.out.println("Please enter correct value!");
                            column = sc.nextInt();
                        }
                        row = row-1;
                        column = column-1;
                        System.out.println("Please enter confirmation(1 for yes and 2 for no): ");
                        int confirmation = sc.nextInt();
                        while((confirmation!=1)&&(confirmation!=2))
                        {
                            System.out.println("Enter correct value - 1 for yes and 2 for no: ");
                            confirmation = sc.nextInt();
                        }
                        if(confirmation==1)
                        {
                            if(m1[row][column].equals("BOOKED"))
                            {
                                System.out.println("Sorry! Already Booked!");
                                h = h-1;
                                continue;
                            }
                            else
                            {
                                System.out.println("All Right! The seat is yours!");
                                ctotal = ctotal+Integer.valueOf(m1[row][column]);
                                m1[row][column] = "BOOKED";
                            }
                        }
                        else
                        {
                            h = h-1;
                            continue;
                        }
                    }
                    System.out.println("Your Bill: ");
                    System.out.println("************************************************************");
                    System.out.println("Seats Booked --->"+not);
                    System.out.println("Movie Name ----->"+ar[0]);
                    System.out.println("Show Time ------>"+t[0]);
                    System.out.println("Customer Total ->"+ctotal);
                    System.out.println("************************************************************");
                }
                else if(tch==1)
                {
                    if(c2==0)
                    {
                        System.out.println("Sorry! We are FULL HOUSE!");
                        continue;
                    }
                    System.out.println("Total Seats left: "+c2);
                    System.out.println("Your ticket options are: ");
                    for(int h=0;h<a;h++)
                    {
                        for(int i=0;i<b;i++)
                        {
                            System.out.print(m2[h][i]+", ");
                        }
                        System.out.println("");
                    }
                    System.out.println("(please note the screen will be on top)");
                    System.out.println("Please enter the number of tickets you would like to buy: ");
                    int not = sc.nextInt();
                    while(not>c2)
                    {
                        System.out.println("Enter correct value! It should be the capacity of the hall!");
                        not = sc.nextInt();
                    }
                    c2 = c2-not;
                    for(int h=0;h<not;h++)
                    {
                        System.out.println("You are booking your number "+(h+1)+" seat!");
                        System.out.println("Please enter the row(with 1 being the closes to the screen): ");
                        int row = sc.nextInt();
                        while(row>a)
                        {
                            System.out.println("Please enter correct value!");
                            row = sc.nextInt();
                        }
                        System.out.println("Please enter the seat number(with 1 being the one in the left): ");
                        int column = sc.nextInt();
                        while(column>b)
                        {
                            System.out.println("Please enter correct value!");
                            column = sc.nextInt();
                        }
                        row = row-1;
                        column = column-1;
                        System.out.println("Please enter confirmation(1 for yes and 2 for no): ");
                        int confirmation = sc.nextInt();
                        while((confirmation!=1)&&(confirmation!=2))
                        {
                            System.out.println("Enter correct value - 1 for yes and 2 for no: ");
                            confirmation = sc.nextInt();
                        }
                        if(confirmation==1)
                        {
                            if(m2[row][column].equals("BOOKED"))
                            {
                                System.out.println("Sorry! Already Booked!");
                                h = h-1;
                                continue;
                            }
                            else
                            {
                                System.out.println("All Right! The seat is yours!");
                                ctotal = ctotal+Integer.valueOf(m2[row][column]);
                                m2[row][column] = "BOOKED";
                            }
                        }
                        else
                        {
                            h = h-1;
                            continue;
                        }
                    }
                    System.out.println("Your Bill: ");
                    System.out.println("************************************************************");
                    System.out.println("Seats Booked --->"+not);
                    System.out.println("Movie Name ----->"+ar[0]);
                    System.out.println("Show Time ------>"+t[1]);
                    System.out.println("Customer Total ->"+ctotal);
                    System.out.println("************************************************************");
                }
                else if(tch==2)
                {
                    if(c3==0)
                    {
                        System.out.println("Sorry! We are FULL HOUSE!");
                        continue;
                    }
                    System.out.println("Total Seats left: "+c3);
                    System.out.println("Your ticket options are: ");
                    for(int h=0;h<a;h++)
                    {
                        for(int i=0;i<b;i++)
                        {
                            System.out.print(m3[h][i]+", ");
                        }
                        System.out.println("");
                    }
                    System.out.println("(please note the screen will be on top)");
                    System.out.println("Please enter the number of tickets you would like to buy: ");
                    int not = sc.nextInt();
                    while(not>c3)
                    {
                        System.out.println("Enter correct value! It should be the capacity of the hall!");
                        not = sc.nextInt();
                    }
                    c3 = c3-not;
                    for(int h=0;h<not;h++)
                    {
                        System.out.println("You are booking your number "+(h+1)+" seat!");
                        System.out.println("Please enter the row(with 1 being the closes to the screen): ");
                        int row = sc.nextInt();
                        while(row>a)
                        {
                            System.out.println("Please enter correct value!");
                            row = sc.nextInt();
                        }
                        System.out.println("Please enter the seat number(with 1 being the one in the left): ");
                        int column = sc.nextInt();
                        while(column>b)
                        {
                            System.out.println("Please enter correct value!");
                            column = sc.nextInt();
                        }
                        row = row-1;
                        column = column-1;
                        System.out.println("Please enter confirmation(1 for yes and 2 for no): ");
                        int confirmation = sc.nextInt();
                        while((confirmation!=1)&&(confirmation!=2))
                        {
                            System.out.println("Enter correct value - 1 for yes and 2 for no: ");
                            confirmation = sc.nextInt();
                        }
                        if(confirmation==1)
                        {
                            if(m3[row][column].equals("BOOKED"))
                            {
                                System.out.println("Sorry! Already Booked!");
                                h = h-1;
                                continue;
                            }
                            else
                            {
                                System.out.println("All Right! The seat is yours!");
                                ctotal = ctotal+Integer.valueOf(m3[row][column]);
                                m3[row][column] = "BOOKED";
                            }
                        }
                        else
                        {
                            h = h-1;
                            continue;
                        }
                    }
                    System.out.println("Your Bill: ");
                    System.out.println("************************************************************");
                    System.out.println("Seats Booked --->"+not);
                    System.out.println("Movie Name ----->"+ar[0]);
                    System.out.println("Show Time ------>"+t[2]);
                    System.out.println("Customer Total ->"+ctotal);
                    System.out.println("************************************************************");
                }
            }
            else if(mch==1)
            {
                if(tch==0)
                {
                    if(c4==0)
                    {
                        System.out.println("Sorry! We are FULL HOUSE!");
                        continue;
                    }
                    System.out.println("Total Seats left: "+c4);
                    System.out.println("Your ticket options are: ");
                    for(int h=0;h<a;h++)
                    {
                        for(int i=0;i<b;i++)
                        {
                            System.out.print(m4[h][i]+", ");
                        }
                        System.out.println("");
                    }
                    System.out.println("(please note the screen will be on top)");
                    System.out.println("Please enter the number of tickets you would like to buy: ");
                    int not = sc.nextInt();
                    while(not>c4)
                    {
                        System.out.println("Enter correct value! It should be the capacity of the hall!");
                        not = sc.nextInt();
                    }
                    c4 = c4-not;
                    for(int h=0;h<not;h++)
                    {
                        System.out.println("You are booking your number "+(h+1)+" seat!");
                        System.out.println("Please enter the row(with 1 being the closes to the screen): ");
                        int row = sc.nextInt();
                        while(row>a)
                        {
                            System.out.println("Please enter correct value!");
                            row = sc.nextInt();
                        }
                        System.out.println("Please enter the seat number(with 1 being the one in the left): ");
                        int column = sc.nextInt();
                        while(column>b)
                        {
                            System.out.println("Please enter correct value!");
                            column = sc.nextInt();
                        }
                        row = row-1;
                        column = column-1;
                        System.out.println("Please enter confirmation(1 for yes and 2 for no): ");
                        int confirmation = sc.nextInt();
                        while((confirmation!=1)&&(confirmation!=2))
                        {
                            System.out.println("Enter correct value - 1 for yes and 2 for no: ");
                            confirmation = sc.nextInt();
                        }
                        if(confirmation==1)
                        {
                            if(m4[row][column].equals("BOOKED"))
                            {
                                System.out.println("Sorry! Already Booked!");
                                h = h-1;
                                continue;
                            }
                            else
                            {
                                System.out.println("All Right! The seat is yours!");
                                ctotal = ctotal+Integer.valueOf(m4[row][column]);
                                m4[row][column] = "BOOKED";
                            }
                        }
                        else
                        {
                            h = h-1;
                            continue;
                        }
                    }
                    System.out.println("Your Bill: ");
                    System.out.println("************************************************************");
                    System.out.println("Seats Booked --->"+not);
                    System.out.println("Movie Name ----->"+ar[1]);
                    System.out.println("Show Time ------>"+t[0]);
                    System.out.println("Customer Total ->"+ctotal);
                    System.out.println("************************************************************");
                }
                else if(tch==1)
                {
                    if(c5==0)
                    {
                        System.out.println("Sorry! We are FULL HOUSE!");
                        continue;
                    }
                    System.out.println("Total Seats left: "+c5);
                    System.out.println("Your ticket options are: ");
                    for(int h=0;h<a;h++)
                    {
                        for(int i=0;i<b;i++)
                        {
                            System.out.print(m5[h][i]+", ");
                        }
                        System.out.println("");
                    }
                    System.out.println("(please note the screen will be on top)");
                    System.out.println("Please enter the number of tickets you would like to buy: ");
                    int not = sc.nextInt();
                    while(not>c5)
                    {
                        System.out.println("Enter correct value! It should be the capacity of the hall!");
                        not = sc.nextInt();
                    }
                    c5 = c5-not;
                    for(int h=0;h<not;h++)
                    {
                        System.out.println("You are booking your number "+(h+1)+" seat!");
                        System.out.println("Please enter the row(with 1 being the closes to the screen): ");
                        int row = sc.nextInt();
                        while(row>a)
                        {
                            System.out.println("Please enter correct value!");
                            row = sc.nextInt();
                        }
                        System.out.println("Please enter the seat number(with 1 being the one in the left): ");
                        int column = sc.nextInt();
                        while(column>b)
                        {
                            System.out.println("Please enter correct value!");
                            column = sc.nextInt();
                        }
                        row = row-1;
                        column = column-1;
                        System.out.println("Please enter confirmation(1 for yes and 2 for no): ");
                        int confirmation = sc.nextInt();
                        while((confirmation!=1)&&(confirmation!=2))
                        {
                            System.out.println("Enter correct value - 1 for yes and 2 for no: ");
                            confirmation = sc.nextInt();
                        }
                        if(confirmation==1)
                        {
                            if(m5[row][column].equals("BOOKED"))
                            {
                                System.out.println("Sorry! Already Booked!");
                                h = h-1;
                                continue;
                            }
                            else
                            {
                                System.out.println("All Right! The seat is yours!");
                                ctotal = ctotal+Integer.valueOf(m5[row][column]);
                                m5[row][column] = "BOOKED";
                            }
                        }
                        else
                        {
                            h = h-1;
                            continue;
                        }
                    }
                    System.out.println("Your Bill: ");
                    System.out.println("************************************************************");
                    System.out.println("Seats Booked --->"+not);
                    System.out.println("Movie Name ----->"+ar[1]);
                    System.out.println("Show Time ------>"+t[1]);
                    System.out.println("Customer Total ->"+ctotal);
                    System.out.println("************************************************************");
                }
                else if(tch==2)
                {
                    if(c6==0)
                    {
                        System.out.println("Sorry! We are FULL HOUSE!");
                        continue;
                    }
                    System.out.println("Total Seats left: "+c6);
                    System.out.println("Your ticket options are: ");
                    for(int h=0;h<a;h++)
                    {
                        for(int i=0;i<b;i++)
                        {
                            System.out.print(m6[h][i]+", ");
                        }
                        System.out.println("");
                    }
                    System.out.println("(please note the screen will be on top)");
                    System.out.println("Please enter the number of tickets you would like to buy: ");
                    int not = sc.nextInt();
                    while(not>c6)
                    {
                        System.out.println("Enter correct value! It should be the capacity of the hall!");
                        not = sc.nextInt();
                    }
                    c6 = c6-not;
                    for(int h=0;h<not;h++)
                    {
                        System.out.println("You are booking your number "+(h+1)+" seat!");
                        System.out.println("Please enter the row(with 1 being the closes to the screen): ");
                        int row = sc.nextInt();
                        while(row>a)
                        {
                            System.out.println("Please enter correct value!");
                            row = sc.nextInt();
                        }
                        System.out.println("Please enter the seat number(with 1 being the one in the left): ");
                        int column = sc.nextInt();
                        while(column>b)
                        {
                            System.out.println("Please enter correct value!");
                            column = sc.nextInt();
                        }
                        row = row-1;
                        column = column-1;
                        System.out.println("Please enter confirmation(1 for yes and 2 for no): ");
                        int confirmation = sc.nextInt();
                        while((confirmation!=1)&&(confirmation!=2))
                        {
                            System.out.println("Enter correct value - 1 for yes and 2 for no: ");
                            confirmation = sc.nextInt();
                        }
                        if(confirmation==1)
                        {
                            if(m6[row][column].equals("BOOKED"))
                            {
                                System.out.println("Sorry! Already Booked!");
                                h = h-1;
                                continue;
                            }
                            else
                            {
                                System.out.println("All Right! The seat is yours!");
                                ctotal = ctotal+Integer.valueOf(m6[row][column]);
                                m6[row][column] = "BOOKED";
                            }
                        }
                        else
                        {
                            h = h-1;
                            continue;
                        }
                    }
                    System.out.println("Your Bill: ");
                    System.out.println("************************************************************");
                    System.out.println("Seats Booked --->"+not);
                    System.out.println("Movie Name ----->"+ar[1]);
                    System.out.println("Show Time ------>"+t[2]);
                    System.out.println("Customer Total ->"+ctotal);
                    System.out.println("************************************************************");
                }
            }
            else if(mch==2)
            {
                if(tch==0)
                {
                    if(c7==0)
                    {
                        System.out.println("Sorry! We are FULL HOUSE!");
                        continue;
                    }
                    System.out.println("Total Seats left: "+c7);
                    System.out.println("Your ticket options are: ");
                    for(int h=0;h<a;h++)
                    {
                        for(int i=0;i<b;i++)
                        {
                            System.out.print(m7[h][i]+", ");
                        }
                        System.out.println("");
                    }
                    System.out.println("(please note the screen will be on top)");
                    System.out.println("Please enter the number of tickets you would like to buy: ");
                    int not = sc.nextInt();
                    while(not>c7)
                    {
                        System.out.println("Enter correct value! It should be the capacity of the hall!");
                        not = sc.nextInt();
                    }
                    c7 = c7-not;
                    for(int h=0;h<not;h++)
                    {
                        System.out.println("You are booking your number "+(h+1)+" seat!");
                        System.out.println("Please enter the row(with 1 being the closes to the screen): ");
                        int row = sc.nextInt();
                        while(row>a)
                        {
                            System.out.println("Please enter correct value!");
                            row = sc.nextInt();
                        }
                        System.out.println("Please enter the seat number(with 1 being the one in the left): ");
                        int column = sc.nextInt();
                        while(column>b)
                        {
                            System.out.println("Please enter correct value!");
                            column = sc.nextInt();
                        }
                        row = row-1;
                        column = column-1;
                        System.out.println("Please enter confirmation(1 for yes and 2 for no): ");
                        int confirmation = sc.nextInt();
                        while((confirmation!=1)&&(confirmation!=2))
                        {
                            System.out.println("Enter correct value - 1 for yes and 2 for no: ");
                            confirmation = sc.nextInt();
                        }
                        if(confirmation==1)
                        {
                            if(m7[row][column].equals("BOOKED"))
                            {
                                System.out.println("Sorry! Already Booked!");
                                h = h-1;
                                continue;
                            }
                            else
                            {
                                System.out.println("All Right! The seat is yours!");
                                ctotal = ctotal+Integer.valueOf(m7[row][column]);
                                m7[row][column] = "BOOKED";
                            }
                        }
                        else
                        {
                            h = h-1;
                            continue;
                        }
                    }
                    System.out.println("Your Bill: ");
                    System.out.println("************************************************************");
                    System.out.println("Seats Booked --->"+not);
                    System.out.println("Movie Name ----->"+ar[2]);
                    System.out.println("Show Time ------>"+t[0]);
                    System.out.println("Customer Total ->"+ctotal);
                    System.out.println("************************************************************");
                }
                else if(tch==1)
                {
                    if(c8==0)
                    {
                        System.out.println("Sorry! We are FULL HOUSE!");
                        continue;
                    }
                    System.out.println("Total Seats left: "+c8);
                    System.out.println("Your ticket options are: ");
                    for(int h=0;h<a;h++)
                    {
                        for(int i=0;i<b;i++)
                        {
                            System.out.print(m8[h][i]+", ");
                        }
                        System.out.println("");
                    }
                    System.out.println("(please note the screen will be on top)");
                    System.out.println("Please enter the number of tickets you would like to buy: ");
                    int not = sc.nextInt();
                    while(not>c8)
                    {
                        System.out.println("Enter correct value! It should be the capacity of the hall!");
                        not = sc.nextInt();
                    }
                    c8 = c8-not;
                    for(int h=0;h<not;h++)
                    {
                        System.out.println("You are booking your number "+(h+1)+" seat!");
                        System.out.println("Please enter the row(with 1 being the closes to the screen): ");
                        int row = sc.nextInt();
                        while(row>a)
                        {
                            System.out.println("Please enter correct value!");
                            row = sc.nextInt();
                        }
                        System.out.println("Please enter the seat number(with 1 being the one in the left): ");
                        int column = sc.nextInt();
                        while(column>b)
                        {
                            System.out.println("Please enter correct value!");
                            column = sc.nextInt();
                        }
                        row = row-1;
                        column = column-1;
                        System.out.println("Please enter confirmation(1 for yes and 2 for no): ");
                        int confirmation = sc.nextInt();
                        while((confirmation!=1)&&(confirmation!=2))
                        {
                            System.out.println("Enter correct value - 1 for yes and 2 for no: ");
                            confirmation = sc.nextInt();
                        }
                        if(confirmation==1)
                        {
                            if(m8[row][column].equals("BOOKED"))
                            {
                                System.out.println("Sorry! Already Booked!");
                                h = h-1;
                                continue;
                            }
                            else
                            {
                                System.out.println("All Right! The seat is yours!");
                                ctotal = ctotal+Integer.valueOf(m8[row][column]);
                                m8[row][column] = "BOOKED";
                            }
                        }
                        else
                        {
                            h = h-1;
                            continue;
                        }
                    }
                    System.out.println("Your Bill: ");
                    System.out.println("************************************************************");
                    System.out.println("Seats Booked --->"+not);
                    System.out.println("Movie Name ----->"+ar[2]);
                    System.out.println("Show Time ------>"+t[1]);
                    System.out.println("Customer Total ->"+ctotal);
                    System.out.println("************************************************************");
                }
                else if(tch==2)
                {
                    if(c9==0)
                    {
                        System.out.println("Sorry! We are FULL HOUSE!");
                        continue;
                    }
                    System.out.println("Total Seats left: "+c9);
                    System.out.println("Your ticket options are: ");
                    for(int h=0;h<a;h++)
                    {
                        for(int i=0;i<b;i++)
                        {
                            System.out.print(m9[h][i]+", ");
                        }
                        System.out.println("");
                    }
                    System.out.println("(please note the screen will be on top)");
                    System.out.println("Please enter the number of tickets you would like to buy: ");
                    int not = sc.nextInt();
                    while(not>c9)
                    {
                        System.out.println("Enter correct value! It should be the capacity of the hall!");
                        not = sc.nextInt();
                    }
                    c9 = c9-not;
                    for(int h=0;h<not;h++)
                    {
                        System.out.println("You are booking your number "+(h+1)+" seat!");
                        System.out.println("Please enter the row(with 1 being the closes to the screen): ");
                        int row = sc.nextInt();
                        while(row>a)
                        {
                            System.out.println("Please enter correct value!");
                            row = sc.nextInt();
                        }
                        System.out.println("Please enter the seat number(with 1 being the one in the left): ");
                        int column = sc.nextInt();
                        while(column>b)
                        {
                            System.out.println("Please enter correct value!");
                            column = sc.nextInt();
                        }
                        row = row-1;
                        column = column-1;
                        System.out.println("Please enter confirmation(1 for yes and 2 for no): ");
                        int confirmation = sc.nextInt();
                        while((confirmation!=1)&&(confirmation!=2))
                        {
                            System.out.println("Enter correct value - 1 for yes and 2 for no: ");
                            confirmation = sc.nextInt();
                        }
                        if(confirmation==1)
                        {
                            if(m9[row][column].equals("BOOKED"))
                            {
                                System.out.println("Sorry! Already Booked!");
                                h = h-1;
                                continue;
                            }
                            else
                            {
                                System.out.println("All Right! The seat is yours!");
                                ctotal = ctotal+Integer.valueOf(m9[row][column]);
                                m9[row][column] = "BOOKED";
                            }
                        }
                        else
                        {
                            h = h-1;
                            continue;
                        }
                    }
                    System.out.println("Your Bill: ");
                    System.out.println("************************************************************");
                    System.out.println("Seats Booked --->"+not);
                    System.out.println("Movie Name ----->"+ar[2]);
                    System.out.println("Show Time ------>"+t[2]);
                    System.out.println("Customer Total ->"+ctotal);
                    System.out.println("************************************************************");
                }
            }
            total = total+ctotal;
        }
        return total;
    }
}