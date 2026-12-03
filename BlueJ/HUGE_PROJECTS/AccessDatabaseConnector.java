import java.util.*;
import java.sql.*;
class AccessDatabaseConnector {
    void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password = "password";
        boolean bool = false;
        System.out.println("Enter password to continue (you only get 1 chance ): ");
        String tpassword = sc.next();
        if(tpassword.equals(password))
        {
            bool = true;
        }
        if(bool==false)
        {
            System.exit(0);
        }
        System.out.println("For how many seconds would you like to see the code for: ");
        int sleeptime = sc.nextInt();
        while((sleeptime>15)||(sleeptime<0))
        {
            System.out.println("For security issues, we cannot permit you to look at the output for more than 15 seconds or less than 0 seconds.");
            System.out.println("Enter time below again: ");
            sleeptime = sc.nextInt();
        }
        String dbURL = "jdbc:ucanaccess://C:/Users/DELL/Documents/Database1.accdb";
        
        String query = "SELECT * FROM Dorm_3 ORDER BY Student_Name, Student_RN";

        try {
            Connection connection = DriverManager.getConnection(dbURL);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                String columnData1 = resultSet.getString("Student_Name");
                System.out.print(columnData1+" - ");
                int columnData2 = resultSet.getInt("Student_RN");
                System.out.println(columnData2);
            }
            String sql1 = "INSERT INTO Dorm_3 (Student_Name, Student_RN) VALUES (?, ?)";
            PreparedStatement stmt1 = connection.prepareStatement(sql1);
            stmt1.setString(1, "Double Check");
            stmt1.setInt(2, 712);
            
            String sql2 = "DELETE FROM Dorm_3 WHERE Student_Name='Double Check'";
            PreparedStatement stmt2 = connection.prepareStatement(sql2);
            
            String sql3 = "UPDATE Dorm_3 SET Student_Name='Double_Check' WHERE Student_RN=712";
            PreparedStatement stmt3 = connection.prepareStatement(sql3);
            
            int rowsAffected1 = stmt1.executeUpdate();
            int rowsAffected2 = stmt2.executeUpdate();
            int rowsAffected3 = stmt3.executeUpdate();
            System.out.println(rowsAffected1+" row(s) inserted.");
            System.out.println(rowsAffected2+" row(s) deleted.");
            System.out.println(rowsAffected3+" row(s) updated");
            resultSet.close();
            statement.close();
            connection.close();
            stmt1.close();
            stmt2.close();
            stmt3.close();
            Thread.sleep(sleeptime*1000);
            System.out.print('\u000c');
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
