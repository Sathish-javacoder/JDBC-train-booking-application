package RailwayTicketBookingApp;

import java.sql.*;


public class TrainDAO extends DBConnection {

    public TrainDAO() throws SQLException {
        super();
    }
    //  Add train
    public void addTrain(int id,String name, String type, int price, int seats)throws SQLException
    {
        String sql ="INSERT INTO train (train_id,train_name, train_type, price, seats) " 
                    +"VALUES (?, ?, ?, ?,?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setString(3, type);
        ps.setInt(4, price);
        ps.setInt(5, seats);

        ps.executeUpdate();
        System.out.println(" Train added successfully!");
    }
    //view train
    public void viewTrains() throws SQLException {
        String q="SELECT * FROM train";
        PreparedStatement ps=con.prepareStatement(q);
        ResultSet rs = ps.executeQuery();

        System.out.println("\nID  NAME       TYPE       PRICE  SEATS");
        while (rs.next()) {
            System.out.println(
                rs.getInt(1) + "  " +
                rs.getString(2) + "  " +
                rs.getString(3) + "  " +
                rs.getInt(4) + "  " +
                rs.getInt(5)
            );
        }
    }
}
