import java.util.*;
class MovieMagic
{
    int year;
    String title;
    float rating;
    MovieMagic()
    {
        year = 0;
        title = "";
        rating = 0.0f;
    }
    void accept()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter Year of Release of Movie below: ");
        year = sc.nextInt();
        System.out.println("Please enter Name of Movie below: ");
        title = sc.next();
    }
    void takerating()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter Number of Viewers to Continue: ");
        int now = sc.nextInt();
        String aln[] = new String[now];
        float alr[] = new float[now];
        float sum = 0.0f;
        for(int h=0;h<now;h++)
        {
            System.out.println("Please enter your First Name below: ");
            aln[h] = sc.next();
            System.out.println("How was your movie? (Give your answer out of 5): ");
            alr[h] = sc.nextFloat();
            sum = sum+alr[h];
        }
        rating = sum/now;
        for(int h=0;h<now;h++)
        {
            System.out.println("Name and Rating - "+aln[h]+", "+alr[h]);
        }
    }
    void display()
    {
        if((0<=rating)&&(rating<=2))
        {
            System.out.println("The movie '"+title+"' realeased in the year "+year+" was a Flop!");
        }
        else if((2.1<=rating)&&(rating<=3.4))
        {
            System.out.println("The movie '"+title+"' realeased in the year "+year+" was a Semi-Hit!");
        }
        else if((3.5<=rating)&&(rating<=4.5))
        {
            System.out.println("The movie '"+title+"' realeased in the year "+year+" was a Hit!");
        }
        else if((4.5<=rating)&&(rating<=5))
        {
            System.out.println("The movie '"+title+"' realeased in the year "+year+" was a Super Hit!");
        }
    }
    void main(String args[])
    {
        MovieMagic ob = new MovieMagic();
        ob.accept();
        ob.takerating();
        ob.display();
        System.out.println("Thank You!");
    }
}