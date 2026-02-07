package RailwayTicketBookingApp;
import java.sql.*;

public class DBConnection {
    public Connection con;

    public DBConnection() throws SQLException {
    	
    	        String url= "jdbc:mysql://localhost:3306/railway_db";
    			String uname= "root";
    			String password="#Sathish1";
    			
        con = DriverManager.getConnection(url,uname,password);
    }
}
