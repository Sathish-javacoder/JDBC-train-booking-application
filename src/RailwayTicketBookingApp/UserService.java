package RailwayTicketBookingApp;

import java.sql.*;

public class UserService extends DBConnection {

    public UserService() throws SQLException {
        super();
    }

    public boolean login(String username, String password) throws SQLException {

        String sql = "SELECT * FROM users WHERE username=? AND password=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();
        return rs.next(); // true if user exists
    }
}
