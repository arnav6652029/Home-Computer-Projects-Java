import java.util.*;
class Pr2
{
    void main(String args[]) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("TIC-TAC-TOE GAME!");
        String a,b,c,d,e,f,g,h,i;
        a = "1";
        b = "2";
        c = "3";
        d = "4";
        e = "5";
        f = "6";
        g = "7";
        h = "8";
        i = "9";
        for(int ab=1;ab<=9;ab++)
        {
            if(ab%3==0)
            {
                System.out.println(ab+" ");
            }
            else
            {
                System.out.print(ab+" ");
            }
        }
        String ofx = "Person X, please enter your number choice below:";
        String ofo = "Person O, Please enter your number choice below:";
        boolean xyz = false;
        int ho = 0;
        int x,o;
        x = 0;
        o = 0;
        while(xyz==false)
        {
            ho = ho+1;
            if(ho%2==0)
            {
                System.out.println(ofo);
                o = sc.nextInt();
            }
            else
            {
                System.out.println(ofx);
                x = sc.nextInt();
            }
            if((x==1)&&(a=="1"))
            {
                a="X";
            }
            else if((x==2)&&(b=="2"))
            {
                b="X";
            }
            else if((x==3)&&(c=="3"))
            {
                c="X";
            }
            else if((x==4)&&(d=="4"))
            {
                d="X";
            }
            else if((x==5)&&(e=="5"))
            {
                e="X";
            }
            else if((x==6)&&(f=="6"))
            {
                f="X";
            }
            else if((x==7)&&(g=="7"))
            {
                g="X";
            }
            else if((x==8)&&(h=="8"))
            {
                h="X";
            }
            else if((x==9)&&(i=="9"))
            {
                i="X";
            }
            else
            {
                ho = ho-1;
                System.out.println("Please Do NOT Try To OVERWRITE!");
            }
            if((o==1)&&(a=="1"))
            {
                a="O";
            }
            else if((o==2)&&(b=="2"))
            {
                b="O";
            }
            else if((o==3)&&(c=="3"))
            {
                c="O";
            }
            else if((o==4)&&(d=="4"))
            {
                d="O";
            }
            else if((o==5)&&(e=="5"))
            {
                e="O";
            }
            else if((o==6)&&(f=="6"))
            {
                f="O";
            }
            else if((o==7)&&(g=="7"))
            {
                g="O";
            }
            else if((o==8)&&(h=="8"))
            {
                h="O";
            }
            else if((o==9)&&(i=="9"))
            {
                i="O";
            }
            else
            {
                ho = ho-1;
                System.out.println("Please Do NOT Try To OVERWRITE!");
            }
            System.out.println(a+" "+b+" "+c+" ");
            System.out.println(d+" "+e+" "+f+" ");
            System.out.println(g+" "+h+" "+i+" ");
            if(((a==b)&&(b==c))||((d==e)&&(e==f))||((g==h)&&(h==i))||((a==d)&&(d==g))||((b==e)&&(e==h))||((c==f)&&(f==i))||((a==e)&&(e==i))||((c==e)&&(e==g)))
            {
                System.out.println("GAME OVER!");
                if(ho%2==0)
                {
                    System.out.println("Person O Wins!");
                }
                else
                {
                    System.out.println("Person X Wins!");
                }
                xyz=true;
            }
            if(ho==9)
            {
                break;
            }
        }
        if(xyz==false)
        {
            System.out.println("GAME OVER!");
            System.out.println("Draw!");
        }
    }
}