import java.sql.*;

public class Record {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/universitydb", "root", "krish");
            String query = "INSERT INTO students (name, rollno) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "Krish Chopra");
            ps.setInt(2, 101);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Connection Successful!");
                System.out.println("Record Inserted Successfully!");
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }//to run and insert the data in in sql i have to download sqlconnecter and paste in folder 
    //to check if data entered in mysql use ''java -cp ".;mysql-connector-j-9.5.0.jar" Record ''
    //in powershellwindow 
}
