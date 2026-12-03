import java.util.*;
class Pr2
{
    Scanner sc = new Scanner(System.in);
    int ns,nmc,nd;
    String s[] = new String[50];
    String mc[] = new String[75];
    String d[] = new String[50];
    int cs[] = new int[50];
    int cmc[] = new int[75];
    int cd[] = new int[50];
    void main(String args[])
    {
        Pr2 ob = new Pr2();
        String password = "password";
        int ar[] = new int[24];
        boolean bool = false;
        int htotal = 0;
        for(int i=0;i<24;i++)
        {
            System.out.println("Are you a staff member of the Restaurant? If yes, enter 1, if not, enter 2: ");
            int uos = sc.nextInt();
            while(uos>2)
            {
                System.out.println("Are you a staff member of the Restaurant? If yes, enter 1, if not, enter 2: ");
                uos = sc.nextInt();
            }
            if(uos==1)
            {
                System.out.println("You have one chance of entering the correct password below: ");
                String wp = sc.next();
                if(wp.equals(password))
                {
                    System.out.println("The following tasks can be done, please choose any one: ");
                    System.out.println("1. Input of names and numbers of Starters, Main Courses and Deserts and also their costs");
                    System.out.println("2. Hour End");
                    int staff = sc.nextInt();
                    if(staff==1)
                    {
                        bool = true;
                        System.out.println("Enter number of starters: ");
                        int no_of_starters = sc.nextInt();
                        System.out.println("Enter number of main courses: ");
                        int no_of_main_course = sc.nextInt();
                        System.out.println("Enter number of deserts: ");
                        int no_of_deserts = sc.nextInt();
                        ns = no_of_starters;
                        nmc = no_of_main_course;
                        nd = no_of_deserts;
                        System.out.println("You are going to enter names of Starters and their costs");
                        for(int h=0;h<ns;h++)
                        {
                            System.out.println("Please enter the name of Starter Number "+(h+1)+": ");
                            s[h] = sc.next();
                            System.out.println("And now please tell us their cost: ");
                            cs[h] = sc.nextInt();
                        }
                        System.out.println("You are going to enter names of Main Courses and their costs");
                        for(int h=0;h<nmc;h++)
                        {
                            System.out.println("Please enter the name of Main Course Number "+(h+1)+": ");
                            mc[h] = sc.next();
                            System.out.println("And now please tell us their cost: ");
                            cmc[h] = sc.nextInt();
                        }
                        System.out.println("You are going to enter names of Deserts and their costs");
                        for(int h=0;h<nd;h++)
                        {
                            System.out.println("Please enter the name of Desert Number "+(h+1)+": ");
                            d[h] = sc.next();
                            System.out.println("And now please tell us their cost: ");
                            cd[h] = sc.nextInt();
                        }
                        i = i-1;
                        continue;
                    }
                    else if(staff==2)
                    {
                        ar[i] = htotal;
                        htotal = 0;
                        continue;
                    }
                    else
                    {
                      i = i-1;
                      continue;
                    }
                }
                else
                {
                    i = i-1;
                    continue;
                }
            }
            else if(bool==false)
            {
                System.out.println("Sorry, but the restaurant is not open yet!");
                i = i-1;
                continue;
            }
            else
            {
                int nsu,nmcu,ndu,stotal,mctotal,dtotal;
                nsu = 0;
                nmcu = 0;
                ndu = 0;
                stotal = 0;
                mctotal = 0;
                dtotal = 0;
                while(true)
                {
                    System.out.println("The following tasks can be done, please choose any one: ");
                    System.out.println("1. Order Starters");
                    System.out.println("2. Order Main Course");
                    System.out.println("3. Order Deserts");
                    System.out.println("4. Get Bill");
                    System.out.println("Please enter your choice in number: ");
                    int ch = sc.nextInt();
                    switch(ch)
                    {
                        case 1:
                            System.out.println("You are going to see the names of Starters and their costs");
                            for(int h=0;h<ns;h++)
                            {
                                System.out.println(s[h]+" - Rs."+cs[h]);
                            }
                            System.out.println("How many Starters would you like?");
                            nsu = sc.nextInt();
                            stotal = 0;
                            for(int h=0;h<nsu;h++)
                            {
                                System.out.println("Please enter your Starter number "+(h+1)+" choice below: ");
                                int CH = sc.nextInt();
                                while(CH>ns)
                                {
                                    System.out.println("Enter correct value: ");
                                    CH = sc.nextInt();
                                }
                                CH = CH-1;
                                System.out.println("How many servings would you want?");
                                int servings = sc.nextInt();
                                System.out.println("Please enter confirmation. 1 for Yes and 2 for No: ");
                                int confirmation = sc.nextInt();
                                while(confirmation>2)
                                {
                                    System.out.println("Enter correct value: ");
                                    confirmation = sc.nextInt();
                                }
                                if(confirmation==1)
                                {
                                    stotal = stotal+(cs[CH]*servings);
                                }
                                else
                                {
                                    h = h-1;
                                    continue;
                                }
                            }
                            break;
                        case 2:
                            System.out.println("You are going to see the names of Main Courses and their costs");
                            for(int h=0;h<nmc;h++)
                            {
                                System.out.println(mc[h]+" - Rs."+cmc[h]);
                            }
                            System.out.println("How many Main Course would you like?");
                            nmcu = sc.nextInt();
                            mctotal = 0;
                            for(int h=0;h<nmcu;h++)
                            {
                                System.out.println("Please enter your Main Course number "+(h+1)+" choice below: ");
                                int CH = sc.nextInt();
                                while(CH>nmc)
                                {
                                    System.out.println("Enter correct value: ");
                                    CH = sc.nextInt();
                                }
                                CH = CH-1;
                                System.out.println("How many servings would you want?");
                                int servings = sc.nextInt();
                                System.out.println("Please enter confirmation. 1 for Yes and 2 for No: ");
                                int confirmation = sc.nextInt();
                                while(confirmation>2)
                                {
                                    System.out.println("Enter correct value: ");
                                    confirmation = sc.nextInt();
                                }
                                if(confirmation==1)
                                {
                                    mctotal = mctotal+(cmc[CH]*servings);
                                }
                                else
                                {
                                    h = h-1;
                                    continue;
                                }
                            }
                            break;
                        case 3:
                            System.out.println("You are going to see the names of Deserts and their costs");
                            for(int h=0;h<nd;h++)
                            {
                                System.out.println(d[h]+" - Rs."+cd[h]);
                            }
                            System.out.println("How many Desert would you like?");
                            ndu = sc.nextInt();
                            dtotal = 0;
                            for(int h=0;h<ndu;h++)
                            {
                                System.out.println("Please enter your Desert number "+(h+1)+" choice below: ");
                                int CH = sc.nextInt();
                                while(CH>nd)
                                {
                                    System.out.println("Enter correct value: ");
                                    CH = sc.nextInt();
                                }
                                CH = CH-1;
                                System.out.println("How many servings would you want?");
                                int servings = sc.nextInt();
                                System.out.println("Please enter confirmation. 1 for Yes and 2 for No: ");
                                int confirmation = sc.nextInt();
                                while(confirmation>2)
                                {
                                    System.out.println("Enter correct value: ");
                                    confirmation = sc.nextInt();
                                }
                                if(confirmation==1)
                                {
                                    dtotal = dtotal+(cd[CH]*servings);
                                }
                                else
                                {
                                    h = h-1;
                                    continue;
                                }
                            }
                            break;
                        case 4: 
                            ob.display_bill(nsu,stotal,nmcu,mctotal,ndu,dtotal);
                            htotal = htotal+stotal+mctotal+dtotal;
                            break;
                        default:
                            break;
                    }
                    if(ch==4)
                    {
                        break;
                    }
                    else if(ch>4)
                    {
                        continue;
                    }
                }
                i = i-1;
                continue;
            }
        }
        System.out.println("Your hourly sales are: ");
        int TOTAL = 0;
        for(int h=0;h<24;h++)
        {
            System.out.println("Hour "+h+": Rs."+ar[h]);
            TOTAL = TOTAL+ar[h];
        }
        int ftotal = TOTAL;
        int ndigits = 1;
        while(ftotal!=0)
        {
            ftotal = ftotal/10;
            ndigits = ndigits+1;
        }
        System.out.println("Well your TOTAL sales are: ");
        System.out.print("*******");
        for(int h=0;h<ndigits;h++)
        {
            System.out.print("*");
        }
        System.out.print("****");
        System.out.println("");
        System.out.println("****RS."+TOTAL+"****");
        System.out.print("*******");
        for(int h=0;h<ndigits;h++)
        {
            System.out.print("*");
        }
        System.out.print("****");
        System.out.println("");
        System.out.println("Thank You for using our program! Hope to see you soon!");
    }
    void display_bill(int nsu,int stotal,int nmcu,int mctotal,int ndu,int dtotal)
    {
        System.out.println("**************************************************");
        System.out.println("No. of Starters -------->"+nsu);
        System.out.println("Cost of Starters ------->Rs."+stotal);
        System.out.println("No. of Main Courses ---->"+nmcu);
        System.out.println("Cost of Main Courses --->Rs."+mctotal);
        System.out.println("No. of Deserts --------->"+ndu);
        System.out.println("Cost of Deserts -------->Rs."+dtotal);
        System.out.println("TOTAL COST ------------->Rs."+(stotal+mctotal+dtotal));
        System.out.println("**************************************************");
        System.out.println("We hope you liked the food! Please do give us some Valuable Recommendations so that take them into Consideration: ");
        String recommendations = sc.nextLine();
    }
}