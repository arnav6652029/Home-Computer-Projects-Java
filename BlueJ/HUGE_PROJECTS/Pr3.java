import java.util.*;
class Pr3
{
    Scanner sc = new Scanner(System.in);
    String teachers[] = new String[50];
    String passwords[] = new String[50];
    int nt = 0;
    int nd = 0;
    int nc = 0;
    int nb = 0;
    int na = 0;
    int ns = 0;
    int nsc = 0;
    int min_acad = 0;
    int min_attend = 0;
    int teacher_details = 0;
    String subject_teachers[] = new String[50];
    int abcd = 100;
    String df[][] = new String[2][abcd];
    String ad[][] = new String[2][abcd];
    String cf[][] = new String[2][abcd];
    String ac[][] = new String[2][abcd];
    String bf[][] = new String[2][abcd];
    String ab[][] = new String[2][abcd];
    String af[][] = new String[2][abcd];
    String aa[][] = new String[2][abcd];
    String sf[][] = new String[2][abcd];
    String as[][] = new String[2][abcd];
    String scf[][] = new String[2][abcd];
    String asc[][] = new String[2][abcd];
    String subject1[][] = new String[2][abcd*6];
    String subject2[][] = new String[2][abcd*6];
    String subject3[][] = new String[2][abcd*6];
    String subject4[][] = new String[2][abcd*6];
    String subject5[][] = new String[2][abcd*6];
    String subject6[][] = new String[2][abcd*6];
    int s1 = 0;
    int s2 = 0;
    int s3 = 0;
    int s4 = 0;
    int s5 = 0;
    int s6 = 0;
    boolean bool1 = false;
    boolean bool2 = false;
    boolean bool3 = false;
    void main(String args[])
    {
        Pr3 ob = new Pr3();
        String pp = "password";
        while(true)
        {
            System.out.println("Are you the Principal or a Teacher? Enter 1 for Principal and 2 for Teacher: ");
            int pt = sc.nextInt();
            while(pt>2)
            {
                System.out.println("Enter correct value: ");
                pt = sc.nextInt();
            }
            if(pt==1)
            {
                System.out.println("Enter password: ");
                String ty = sc.next();
                if(ty.equals(pp))
                {
                    System.out.println("You can now enter the data.");
                    System.out.println("Please enter what you want to edit. 1 for Teachers, 2 for Students and 3 for Results!");
                    int ch = sc.nextInt();
                    while(ch>3)
                    {
                        System.out.println("Enter correct value: ");
                        ch = sc.nextInt();
                    }
                    if(ch==1)
                    {
                        bool1 = true;
                    }
                    else if(ch==2)
                    {
                        bool2 = true;
                    }
                    else if(ch==3)
                    {
                        bool3 = true;
                    }
                    ob.pinput(ch);
                    continue;
                }
                else
                {
                    continue;
                }
            }
            else if(bool1==false)
            {
                System.out.println("Sorry, but the principal has not entered data yet!");
                continue;
            }
            else if(bool2==false)
            {
                System.out.println("Sorry, but the principal has not entered data yet!");
                continue;
            }
            else if(bool3==false)
            {
                System.out.println("Sorry, but the principal has not entered data yet!");
                continue;
            }
            else if(pt==2)
            {
                int ct = 0;
                ct = ob.checkteacher();
                if(ct==1)
                {
                    continue;
                }
                System.out.println("Teacher, now you may perform the following tasks: ");
                System.out.println("1. Take Attendance");
                System.out.println("2. Give Marks");
                System.out.println("3. Do Both");
                System.out.println("4. Edit Students in your Subject");
                System.out.println("5. Get Report Cards");
                System.out.println("Please enter your choice(in number) below: ");
                int tch = sc.nextInt();
                while(tch>5)
                {
                    System.out.println("Enter correct value: ");
                    tch = sc.nextInt();
                }
                if(tch==1)
                {
                    ob.attendance();
                }
                else if(tch==2)
                {
                    ob.marks();
                }
                else if(tch==3)
                {
                    ob.attendance();
                    ob.marks();
                }
                else if(tch==4)
                {
                    ob.edit_student_subject();
                }
                else
                {
                    ob.report_card();
                }
            }
        }
    }
    void pinput(int ch)
    {
        if(ch==1)
        {
            System.out.println("Please enter the number of teachers you have: ");
            nt = sc.nextInt();
            bool1 = true;
            for(int h=0;h<nt;h++)
            {
                System.out.println((h+1)+". Please enter the username of the teacher: ");
                teachers[h] = sc.next();
                System.out.println("Please enter their password: ");
                passwords[h] = sc.next();
                System.out.println("And now, please enter their subject: ");
                subject_teachers[h] = sc.next();
            }
        }
        else if(ch==2)
        {
            System.out.println("Please enter which form you want to edit. 1 for D, 2 for C, etc.: ");
            int form = sc.nextInt();
            bool2 = true;
            while(form>6)
            {
                System.out.println("Enter correct value: ");
                form = sc.nextInt();
            }
            if(form==1)
            {
                System.out.println("Please enter the number of students in D Form: ");
                nd = sc.nextInt();
                for(int h=0;h<nd;h++)
                {
                    System.out.println((h+1)+". Please enter the name of the student: ");
                    df[0][h] = sc.next();
                    System.out.println("Now, please enter their roll number: ");
                    df[1][h] = sc.next();
                    ad[1][h] = df[1][h];
                    ad[0][h] = "0";
                }
            }
            else if(form==2)
            {
                System.out.println("Please enter the number of students in C Form: ");
                nc = sc.nextInt();
                for(int h=0;h<nc;h++)
                {
                    System.out.println((h+1)+". Please enter the name of the student: ");
                    cf[0][h] = sc.next();
                    System.out.println("Now, please enter their roll number: ");
                    cf[1][h] = sc.next();
                    ac[1][h] = cf[1][h];
                    ac[0][h] = "0";
                }
            }
            else if(form==3)
            {
                System.out.println("Please enter the number of students in B Form: ");
                nb = sc.nextInt();
                for(int h=0;h<nb;h++)
                {
                    System.out.println((h+1)+". Please enter the name of the student: ");
                    bf[0][h] = sc.next();
                    System.out.println("Now, please enter their roll number: ");
                    bf[1][h] = sc.next();
                    ab[1][h] = bf[1][h];
                    ab[0][h] = "0";
                }
            }
            else if(form==4)
            {
                System.out.println("Please enter the number of students in A Form: ");
                na = sc.nextInt();
                for(int h=0;h<na;h++)
                {
                    System.out.println((h+1)+". Please enter the name of the student: ");
                    af[0][h] = sc.next();
                    System.out.println("Now, please enter their roll number: ");
                    af[1][h] = sc.next();
                    aa[1][h] = af[1][h];
                    aa[0][h] = "0";
                }
            }
            else if(form==5)
            {
                System.out.println("Please enter the number of students in S Form: ");
                ns = sc.nextInt();
                for(int h=0;h<ns;h++)
                {
                    System.out.println((h+1)+". Please enter the name of the student: ");
                    sf[0][h] = sc.next();
                    System.out.println("Now, please enter their roll number: ");
                    sf[1][h] = sc.next();
                    as[1][h] = sf[1][h];
                    as[0][h] = "0";
                }
            }
            else if(form==6)
            {
                System.out.println("Please enter the number of students in SC Form: ");
                nsc = sc.nextInt();
                for(int h=0;h<nsc;h++)
                {
                    System.out.println((h+1)+". Please enter the name of the student: ");
                    scf[0][h] = sc.next();
                    System.out.println("Now, please enter their roll number: ");
                    scf[1][h] = sc.next();
                    asc[1][h] = scf[1][h];
                    asc[0][h] = "0";
                }
            }
        }
        else
        {
            bool3 = true;
            System.out.println("Please enter the Minimum Academic Average Required by a Student below: ");
            min_acad = sc.nextInt();
            System.out.println("Now, please enter the Minimum Attendance Average (in 1 subject) Required by a Student below: ");
            min_attend = sc.nextInt();
        }
    }
    int checkteacher()
    {
        System.out.println("You have one chance of entering correct username. Please enter your username below: ");
        String username = sc.next();
        System.out.println("You have one chance of entering correct password. Please enter your password below: ");
        String password = sc.next();
        boolean is_username = false;
        int cu = 0;
        for(int h=0;h<nt;h++)
        {
            String check_username = teachers[h];
            cu = h;
            if(check_username.equals(username))
            {
                is_username = true;
                break;
            }
        }
        if(is_username==false)
        {
            return 1;
        }
        String check_password = passwords[cu];
        if(check_password.equals(password))
        {
            teacher_details = cu;
            return 0;
        }
        return 1;
    }
    void attendance()
    {
        System.out.println("Please enter which form's attendance you are taking. 1 for D, 2 for C, etc.: ");
        int tch = sc.nextInt();
        while(tch>6)
        {
            System.out.println("Enter correct value: ");
            tch = sc.nextInt();
        }        
        System.out.println("Please note that you do not need to mark absent just enter 1 for present.");
        System.out.println("How many students are physically currently situated in your class: ");
        int nstd = sc.nextInt();
        if(tch==1)
        {
            for(int h=0;h<nstd;h++)
            {
                System.out.println((h+1)+". Now, please enter their roll number: ");
                String roll_no = sc.next();
                boolean is_rn = false;
                for(int i=0;i<nd;i++)
                {
                    String checkrn = ad[1][i];
                    if(checkrn.equals(roll_no))
                    {
                        ad[0][h] = String.valueOf((Integer.valueOf(ad[0][i]))+1);
                        is_rn = true;
                        break;
                    }
                }
                if(is_rn==false)
                {
                    System.out.println("Please enter correct value next time. We are not taking away a chance from you.");
                    h = h-1;
                    continue;
                }
            }
        }
        else if(tch==2)
        {
            for(int h=0;h<nstd;h++)
            {
                System.out.println((h+1)+". Now, please enter their roll number: ");
                String roll_no = sc.next();
                boolean is_rn = false;
                for(int i=0;i<nc;i++)
                {
                    String checkrn = ac[1][i];
                    if(checkrn.equals(roll_no))
                    {
                        ac[0][h] = String.valueOf((Integer.valueOf(ac[0][i]))+1);
                        is_rn = true;
                        break;
                    }
                }
                if(is_rn==false)
                {
                    System.out.println("Please enter correct value next time. We are not taking away a chance from you.");
                    h = h-1;
                    continue;
                }
            }
        }
        else if(tch==3)
        {
            for(int h=0;h<nstd;h++)
            {
                System.out.println((h+1)+". Now, please enter their roll number: ");
                String roll_no = sc.next();
                boolean is_rn = false;
                for(int i=0;i<nb;i++)
                {
                    String checkrn = ab[1][i];
                    if(checkrn.equals(roll_no))
                    {
                        ab[0][h] = String.valueOf((Integer.valueOf(ab[0][i]))+1);
                        is_rn = true;
                        break;
                    }
                }
                if(is_rn==false)
                {
                    System.out.println("Please enter correct value next time. We are not taking away a chance from you.");
                    h = h-1;
                    continue;
                }
            }
        }
        else if(tch==4)
        {
            for(int h=0;h<nstd;h++)
            {
                System.out.println((h+1)+". Now, please enter their roll number: ");
                String roll_no = sc.next();
                boolean is_rn = false;
                for(int i=0;i<na;i++)
                {
                    String checkrn = aa[1][i];
                    if(checkrn.equals(roll_no))
                    {
                        aa[0][h] = String.valueOf((Integer.valueOf(aa[0][i]))+1);
                        is_rn = true;
                        break;
                    }
                }
                if(is_rn==false)
                {
                    System.out.println("Please enter correct value next time. We are not taking away a chance from you.");
                    h = h-1;
                    continue;
                }
            }
        }
        else if(tch==5)
        {
            for(int h=0;h<nstd;h++)
            {
                System.out.println((h+1)+". Now, please enter their roll number: ");
                String roll_no = sc.next();
                boolean is_rn = false;
                for(int i=0;i<ns;i++)
                {
                    String checkrn = as[1][i];
                    if(checkrn.equals(roll_no))
                    {
                        as[0][h] = String.valueOf((Integer.valueOf(as[0][i]))+1);
                        is_rn = true;
                        break;
                    }
                }
                if(is_rn==false)
                {
                    System.out.println("Please enter correct value next time. We are not taking away a chance from you.");
                    h = h-1;
                    continue;
                }
            }
        }
        else if(tch==6)
        {
            for(int h=0;h<nstd;h++)
            {
                System.out.println((h+1)+". Now, please enter their roll number: ");
                String roll_no = sc.next();
                boolean is_rn = false;
                for(int i=0;i<nsc;i++)
                {
                    String checkrn = asc[1][i];
                    if(checkrn.equals(roll_no))
                    {
                        asc[0][h] = String.valueOf((Integer.valueOf(asc[0][i]))+1);
                        is_rn = true;
                        break;
                    }
                }
                if(is_rn==false)
                {
                    System.out.println("Please enter correct value next time. We are not taking away a chance from you.");
                    h = h-1;
                    continue;
                }
            }
        }
    }
    void marks()
    {
        if(subject_teachers[teacher_details].equals("Mathematics"))
        {
            System.out.println("You can now enter the marks for Mathematics students: ");
            for(int h=0;h<s1;h++)
            {
                System.out.println((h+1)+". Roll Number: "+subject1[0][h]+". Please enter marks below: ");
                subject1[1][h] = sc.next();
            }
        }
        else if(subject_teachers[teacher_details].equals("English"))
        {
            System.out.println("You can now enter the marks for English students: ");
            for(int h=0;h<s2;h++)
            {
                System.out.println((h+1)+". Roll Number: "+subject2[0][h]+". Please enter marks below: ");
                subject2[1][h] = sc.next();
            }
        }
        else if(subject_teachers[teacher_details].equals("Hindi"))
        {
            System.out.println("You can now enter the marks for Hindi students: ");
            for(int h=0;h<s3;h++)
            {
                System.out.println((h+1)+". Roll Number: "+subject3[0][h]+". Please enter marks below: ");
                subject3[1][h] = sc.next();
            }
        }
        else if(subject_teachers[teacher_details].equals("Science"))
        {
            System.out.println("You can now enter the marks for Science students: ");
            for(int h=0;h<s4;h++)
            {
                System.out.println((h+1)+". Roll Number: "+subject4[0][h]+". Please enter marks below: ");
                subject4[1][h] = sc.next();
            }
        }
        else if(subject_teachers[teacher_details].equals("Humanities"))
        {
            System.out.println("You can now enter the marks for Humanities students: ");
            for(int h=0;h<s5;h++)
            {
                System.out.println((h+1)+". Roll Number: "+subject5[0][h]+". Please enter marks below: ");
                subject5[1][h] = sc.next();
            }
        }
        else if(subject_teachers[teacher_details].equals("Arts"))
        {
            System.out.println("You can now enter the marks for Arts students: ");
            for(int h=0;h<s6;h++)
            {
                System.out.println((h+1)+". Roll Number: "+subject6[0][h]+". Please enter marks below: ");
                subject6[1][h] = sc.next();
            }
        }
        else
        {
            System.out.println("We are sorry, but you cannot perform any tasks as the Principal may have made an error while giving us your role.");
        }
    }
    void edit_student_subject()
    {
        if(subject_teachers[teacher_details].equals("Mathematics"))
        {
            System.out.println("Please enter the number of students studying Mathematics: ");
            s1 = sc.nextInt();
            for(int h=0;h<s1;h++)
            {
                System.out.println("Now, please enter their Roll. Number: ");
                subject1[0][h] = sc.next();
            }
        }
        else if(subject_teachers[teacher_details].equals("English"))
        {
            System.out.println("Please enter the number of students studying English: ");
            s2 = sc.nextInt();
            for(int h=0;h<s2;h++)
            {
                System.out.println("Now, please enter their Roll. Number: ");
                subject2[0][h] = sc.next();
            }
        }
        else if(subject_teachers[teacher_details].equals("Hindi"))
        {
            System.out.println("Please enter the number of students studying Hindi: ");
            s3 = sc.nextInt();
            for(int h=0;h<s3;h++)
            {
                System.out.println("Now, please enter their Roll. Number: ");
                subject3[0][h] = sc.next();
            }
        }
        else if(subject_teachers[teacher_details].equals("Science"))
        {
            System.out.println("Please enter the number of students studying Science: ");
            s4 = sc.nextInt();
            for(int h=0;h<s4;h++)
            {
                System.out.println("Now, please enter their Roll. Number: ");
                subject4[0][h] = sc.next();
            }
        }
        else if(subject_teachers[teacher_details].equals("Humanities"))
        {
            System.out.println("Please enter the number of students studying Humanities: ");
            s5 = sc.nextInt();
            for(int h=0;h<s5;h++)
            {
                System.out.println("Now, please enter their Roll. Number: ");
                subject5[0][h] = sc.next();
            }
        }
        else if(subject_teachers[teacher_details].equals("Arts"))
        {
            System.out.println("Please enter the number of students studying Arts: ");
            s6 = sc.nextInt();
            for(int h=0;h<s6;h++)
            {
                System.out.println("Now, please enter their Roll. Number: ");
                subject6[0][h] = sc.next();
            }
        }
        else
        {
            System.out.println("We are sorry, but you cannot perform any tasks as the Principal may have made an error while giving us your role.");
        }
    }
    void report_card()
    {
        System.out.println("Please enter the number of Report Cards you want below: ");
        int nrc = sc.nextInt();
        for(int h=0;h<nrc;h++)
        {
            System.out.println("Please enter the Roll Number of the Student below: ");
            String roll_no= sc.next();
            String name = "";
            int at = 0;
            for(int i=0;i<nd;i++)
            {
                if(df[1][i].equals(roll_no))
                {
                    name = df[0][i];
                    for(int j=0;j<nd;j++)
                    {
                        if(ad[1][j].equals(roll_no))
                        {
                            at = Integer.valueOf(ad[0][j]);
                        }
                    }
                    break;
                }
            }
            for(int i=0;i<nc;i++)
            {
                if(cf[1][i].equals(roll_no))
                {
                    name = cf[0][i];
                    for(int j=0;j<nc;j++)
                    {
                        if(ac[1][j].equals(roll_no))
                        {
                            at = Integer.valueOf(ac[0][j]);
                        }
                    }
                    break;
                }
            }
            for(int i=0;i<nb;i++)
            {
                if(bf[1][i].equals(roll_no))
                {
                    name = bf[0][i];
                    for(int j=0;j<nb;j++)
                    {
                        if(ab[1][j].equals(roll_no))
                        {
                            at = Integer.valueOf(ab[0][j]);
                        }
                    }
                    break;
                }
            }
            for(int i=0;i<na;i++)
            {
                if(af[1][i].equals(roll_no))
                {
                    name = af[0][i];
                    for(int j=0;j<na;j++)
                    {
                        if(aa[1][j].equals(roll_no))
                        {
                            at = Integer.valueOf(aa[0][j]);
                        }
                    }
                    break;
                }
            }
            for(int i=0;i<ns;i++)
            {
                if(sf[1][i].equals(roll_no))
                {
                    name = sf[0][i];
                    for(int j=0;j<ns;j++)
                    {
                        if(as[1][j].equals(roll_no))
                        {
                            at = Integer.valueOf(as[0][j]);
                        }
                    }
                    break;
                }
            }
            for(int i=0;i<nsc;i++)
            {
                if(scf[1][i].equals(roll_no))
                {
                    name = scf[0][i];
                    for(int j=0;j<nsc;j++)
                    {
                        if(asc[1][j].equals(roll_no))
                        {
                            at = Integer.valueOf(asc[0][j]);
                        }
                    }
                    break;
                }
            }
            int marks1 = 200;
            int marks2 = 200;
            int marks3 = 200;
            int marks4 = 200;
            int marks5 = 200;
            int marks6 = 200;
            for(int i=0;i<s1;i++)
            {
                if(subject1[0][h].equals(roll_no))
                {
                    marks1 = Integer.valueOf(subject1[1][h]);
                }
            }
            for(int i=0;i<s2;i++)
            {
                if(subject2[0][h].equals(roll_no))
                {
                    marks2 = Integer.valueOf(subject2[1][h]);
                }
            }
            for(int i=0;i<s3;i++)
            {
                if(subject3[0][h].equals(roll_no))
                {
                    marks3 = Integer.valueOf(subject3[1][h]);
                }
            }
            for(int i=0;i<s4;i++)
            {
                if(subject4[0][h].equals(roll_no))
                {
                    marks4 = Integer.valueOf(subject4[1][h]);
                }
            }
            for(int i=0;i<s5;i++)
            {
                if(subject5[0][h].equals(roll_no))
                {
                    marks5 = Integer.valueOf(subject5[1][h]);
                }
            }
            for(int i=0;i<s6;i++)
            {
                if(subject6[0][h].equals(roll_no))
                {
                    marks6 = Integer.valueOf(subject6[1][h]);
                }
            }
            String print1 = String.valueOf(marks1);
            String print2 = String.valueOf(marks2);
            String print3 = String.valueOf(marks3);
            String print4 = String.valueOf(marks4);
            String print5 = String.valueOf(marks5);
            String print6 = String.valueOf(marks6);
            int avco = 6;
            double average = 0;
            if(marks1==200)
            {
                print1 = "NILL";
                avco = avco-1;
                marks1 = 0;
            }
            if(marks2==200)
            {
                print2 = "NILL";
                avco = avco-1;
                marks2 = 0;
            }
            if(marks3==200)
            {
                print3 = "NILL";
                avco = avco-1;
                marks3 = 0;
            }
            if(marks4==200)
            {
                print4 = "NILL";
                avco = avco-1;
                marks4 = 0;
            }
            if(marks5==200)
            {
                print5 = "NILL";
                avco = avco-1;
                marks5 = 0;
            }
            if(marks6==200)
            {
                print6 = "NILL";
                avco = avco-1;
                marks6 = 0;
            }
            average = (marks1+marks2+marks3+marks4+marks5+marks6)/avco;
            at = at/avco;
            boolean pass = true;
            System.out.println("********************************************************************************");
            System.out.println("Name: "+name);
            System.out.println("Roll No.: "+roll_no);
            System.out.println("Mathematics: "+print1);
            System.out.println("English: "+print2);
            System.out.println("Hindi: "+print3);
            System.out.println("Science: "+print4);
            System.out.println("Humanities: "+print5);
            System.out.println("Arts: "+print6);
            System.out.println("Academic Average: "+average);
            System.out.println("Attendance Average: "+at);
            if(average<min_acad)
            {
                System.out.println("Not Met Academic Average. Minimum Required Average is "+min_acad);
                pass = false;
            }
            else
            {
                System.out.println("Met Academic Average. Minimum Required Average is "+min_acad);
            }
            if(at<min_attend)
            {
                System.out.println("Not Met Attendance Average. Minimum Required Average is "+min_attend);
                pass = false;
            }
            else
            {
                System.out.println("Met Attendance Average. Minimum Required Average is "+min_attend);
            }
            System.out.println("Passing Condition: "+pass);
            System.out.println("********************************************************************************");
        }
    }
}