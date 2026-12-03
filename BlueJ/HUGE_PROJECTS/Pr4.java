import java.util.*;
import java.sql.*;
class Pr4
{
    public static void main(String args[])throws ClassNotFoundException, SQLException
    {
        Scanner sc = new Scanner(System.in);
        Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
        Connection con = DriverManager.getConnection("jdbc:odbc:Test_DB");
        Statement st = con.createStatement();
        ResultSet rs1 = st.executeQuery("select * from Dorm_3");
        ResultSet rs2 = st.executeQuery("select * from Dorm_3(BH)");
        while(rs1.next())
        {
            System.out.print(rs1.getInt(1));
            System.out.print(rs1.getString(2));
            System.out.print(rs1.getInt(3));
            System.out.print(rs1.getInt(4));
            System.out.print(rs1.getString(5));
            System.out.print(rs2.getString(2));
        }
    }
}