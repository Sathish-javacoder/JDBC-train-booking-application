package RailwayTicketBookingApp;

import java.sql.*;

public class AdminService extends DBConnection {

    public AdminService() throws SQLException {
        super();
    }

    //  admin login
    public boolean login(String username, String password) throws SQLException {

        String sql = "SELECT * FROM admin WHERE username=? AND password=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();
        return rs.next();
    }
}


