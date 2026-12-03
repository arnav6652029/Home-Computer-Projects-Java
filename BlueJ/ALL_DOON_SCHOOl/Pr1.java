import java.util.*;
class Pr1{
    void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Pr1 ob = new Pr1();
        System.out.println("Hello there! This is a self-made project by Arnav Kejriwal.");
        System.out.println("Here, you may enter as many numbers as you want to input and we shall tell you whether are or are not: ");
        System.out.println("1. Zero");
        System.out.println("2. Positive");
        System.out.println("3. Negative");
        System.out.println("4. Palindromic");
        System.out.println("5. Prime");
        System.out.println("6. Perfect");
        System.out.println("7. Even");
        System.out.println("8. Odd");
        System.out.println("9. Armstrong");
        System.out.println("10. Neon");
        System.out.println("11. Pronic");
        System.out.println("12. Automorphic");
        System.out.println("13. Buzz");
        System.out.println("14. Or Krishnamurty Number");
        System.out.println();
        System.out.println("We shall also tell you their: ");
        System.out.println("1. Sum");
        System.out.println("2. Squares");
        System.out.println("3. Cubes");
        System.out.println("4. Number of factors");
        System.out.println("5. Factorials");
        System.out.println("6. And Sum of first digits");
        System.out.println("");
        System.out.println("Please enter the number of numbers you would like to input below: ");
        int nn;
        nn = sc.nextInt();
        int an[] = new int[nn];
        for(int h=0;h<nn;h++)
        {
            System.out.println((h+1)+". Please enter your number below: ");
            an[h] = sc.nextInt();
        }
        int sofd, sum = 0;
        sofd = 0;
        for(int h=0;h<nn;h++)
        {
            System.out.println("");
            System.out.println("-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-x-");
            System.out.println("");
            String zer,posneg,pal,pri,per,oddeve,arm,neo,pro,aut,buz,kri;
            int squ,cub,facno,factorial;
            int ffd;
            int n = an[h];
            zer = ob.zero(n);
            posneg = ob.positivenegative(n);
            pal = ob.palindrome(n);
            per = ob.perfect(n);
            oddeve = ob.oddeven(n);
            arm = ob.armstrong(n);
            neo = ob.neon(n);
            pro = ob.pronic(n);
            aut = ob.automorphic(n);
            buz = ob.buzz(n);
            kri = ob.krishnamurty(n);
            squ = ob.square(n);
            cub = ob.cube(n);
            facno = ob.numberoffactors(n);
            factorial = ob.findfactorial(n);
            ffd = ob.findfirstdigit(n);
            sofd = sofd+ffd;
            sum = sum+n;
            System.out.println(n+" is"+zer+"a zero!");
            System.out.println(n+" is"+posneg+"!");
            System.out.println(n+" is"+pal+"a palindrome!");
            System.out.println(n+" is"+per+"perfect!");
            System.out.println(n+" is"+oddeve+"!");
            System.out.println(n+" is"+arm+"armstrong!");
            System.out.println(n+" is"+neo+"neon!");
            System.out.println(n+" is"+pro+"pronic!");
            System.out.println(n+" is"+aut+"automorphic!");
            System.out.println(n+" is"+buz+"a buzz number!");
            System.out.println(n+" is"+kri+"a krishnamurty number!");
            System.out.println("");
            System.out.println(n+"'s Square is "+squ+"!");
            System.out.println(n+"'s Cube is "+cub+"!");
            System.out.println(n+" has "+facno+" number of factors!");
            System.out.println(n+"'s factorial is "+factorial+"!");
        }
        System.out.print("All the numbers you had input are ");
        for(int h=0;h<nn;h++)
        {
            System.out.print(an[h]+", ");
        }
        System.out.println("");
        System.out.println("Therefore, their sum is "+sum+" and the sum of their first digits is "+sofd+"!");
        System.out.println("If you have any comments or suggestions please type them below: ");
        String comsug = sc.nextLine();
        System.out.println("We will surely keep that in mind. Thank You, Please Do Visit Again!");
    }
    String zero(int tn)
    {
        String yes,no;
        yes = " ";
        no = " not ";
        if(tn==0)
        {
            return yes;
        }
        else
        {
            return no;
        }
    }
    String positivenegative(int tn)
    {
        String yes,no,equal;
        yes = " Positive and not Negative";
        no = " Negative and not Positive";
        equal = " Neither Positive or Negative";
        if(tn>0)
        {
            return yes;
        }
        else if(tn<0)
        {
            return no;
        }
        else
        {
            return equal;
        }
    }
    String palindrome(int tn)
    {
        String yes,no;
        yes = " ";
        no = " not ";
        int a,b = 0;
        int fn = tn;
        while(fn!=0)
        {
            a = fn%10;
            b = (b*10)+a;
            fn = fn/10;
        }
        if(b==tn)
        {
            return yes;
        }
        else
        {
            return no;
        }
    }
    String prime(int tn)
    {
        String yes,no;
        yes = " ";
        no = " not ";
        int nf = 0;
        for(int h=1;h<=tn;h++)
        {
            if(tn%h==0)
            {
                nf = nf+1;
            }
        }
        if(nf==2)
        {
            return yes;
        }
        else
        {
            return no;
        }
    }
    String perfect(int tn)
    {
        String yes,no;
        yes = " ";
        no = " not ";
        int sf = 0;
        for(int h=1;h<tn;h++)
        {
            if(tn%h==0)
            {
                sf = sf+h;
            }
        }
        if(sf==tn)
        {
            return yes;
        }
        else
        {
            return no;
        }
    }
    String oddeven(int tn)
    {
        String yes,no;
        yes = " Even and not Odd";
        no = " Odd and not Even";
        if(tn%2==0)
        {
            return yes;
        }
        else
        {
            return no;
        }
    }
    String armstrong(int tn)
    {
        String yes,no;
        yes = " ";
        no = " not ";
        int a,b = 0;
        int c = 1;
        int fn = tn;
        while(fn!=0)
        {
            a = fn%10;
            c = a*a*a;
            b = b+c;
            fn = fn/10;
        }
        if(b==tn)
        {
            return yes;
        }
        else
        {
            return no;
        }
    }
    String neon(int tn)
    {
        String yes,no;
        yes = " ";
        no = " not ";
        int a,b = 0;
        int sn = tn*tn;
        int fn = sn;
        while(fn!=0)
        {
            a = fn%10;
            b = b+a;
            fn = fn/10;
        }
        if(b==tn)
        {
            return yes;
        }
        else
        {
            return no;
        }
    }
    String pronic(int tn)
    {
        String yes,no;
        yes = " ";
        no = " not ";
        int tp = 0;
        for(int h=1;h<tn;h++)
        {
            if(h*(h+1)==tn)
            {
                tp = tp+1;
            }
        }
        if(tp!=0)
        {
            return yes;
        }
        else
        {
            return no;
        }
    }
    String automorphic(int tn)
    {
        String yes,no;
        yes = " ";
        no = " not ";
        int a,b,c = 0;
        b=0;
        int fn = tn;
        while(fn!=0)
        {
            fn = fn/10;
            c = c+1;
        }
        int sq = tn*tn;
        fn = sq;
        while(fn!=0)
        {
            a = fn%10;
            b = (b*10)+fn;
            c = c-1;
            if(c==0)
            {
                break;
            }
        }
        if(b==tn)
        {
            return yes;
        }
        else
        {
            return no;
        }
    }
    String buzz(int tn)
    {
        String yes,no;
        yes = " ";
        no = " not ";
        if((tn%7==0)||(tn%10==7))
        {
            return yes;
        }
        else
        {
            return no;
        }
    }
    String krishnamurty(int tn)
    {
        String yes,no;
        yes = " ";
        no = " not ";
        int sf = 0;
        int ef = 1;
        int fn = tn;
        int a;
        while(fn!=0)
        {
            a = fn%10;
            fn = fn/10;
            for(int b=1;b<=a;b++)
            {
                ef = ef*b;
            }
            sf = sf+ef;
        }
        if(sf==tn)
        {
            return yes;
        }
        else
        {
            return no;
        }
    }
    int square(int tn)
    {
        int sq = tn*tn;
        return sq;
    }
    int cube(int tn)
    {
        int cu = tn*tn*tn;
        return cu;
    }
    int numberoffactors(int tn)
    {
        int nof = 0;
        for(int a=1;a<=tn;a++)
        {
            if(tn%a==0)
            {
                nof = nof+1;
            }
        }
        return nof;
    }
    int findfactorial(int tn)
    {
        int f = 1;
        for(int a=1;a<=tn;a++)
        {
            f = f*a;
        }
        return f;
    }
    int findfirstdigit(int tn)
    {
        int a;
        int fn=tn;
        while(fn>=10)
        {
            a = fn%10;
            fn = fn/10;
        }
        return fn;
    }
}