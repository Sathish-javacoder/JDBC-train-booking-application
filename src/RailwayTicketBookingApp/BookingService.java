package RailwayTicketBookingApp;

import java.sql.*;
import java.util.Scanner;

public class BookingService extends DBConnection {

    public BookingService() throws SQLException {
        super();
    }

    public void bookTicket() throws SQLException {

        Scanner sc = new Scanner(System.in);

        // Booking person details
        System.out.print("Booking Person Name: ");
        String bookingPerson = sc.nextLine();
        System.out.print("Booking Person Age: ");
        int bookingAge = sc.nextInt();
        String bookingSql ="INSERT INTO booking (booking_person, booking_person_age)"
        		            +"VALUES (?, ?)";
       PreparedStatement bookingPs =con.prepareStatement(bookingSql);
                bookingPs.setString(1, bookingPerson);
                bookingPs.setInt(2, bookingAge);
           		bookingPs.executeUpdate();
        		 

        // Train selection
        System.out.print("Enter Train ID: ");
        int trainId = sc.nextInt();
        String q="SELECT price FROM train WHERE train_id=?";
        PreparedStatement trainPs =con.prepareStatement(q);             
                          trainPs.setInt(1, trainId);
        ResultSet trow = trainPs.executeQuery();      
        if (!trow.next())
        {
            System.out.println("Invalid Train ID");       
        }
        int basePrice = trow.getInt("price");

        //to view  Destination list
        System.out.println("\nAvailable Destinations:");
        String adq="SELECT * FROM destination";
        PreparedStatement a_dest_ps =con.prepareStatement(adq);
        ResultSet drow = a_dest_ps.executeQuery();
        while (drow.next()) 
        {
            System.out.println(drow.getInt("dest_id") + ". " +drow.getString("travel_to"));
        }
        
       //choose destination        
        System.out.print("Choose Destination ID: ");
        int destId = sc.nextInt();      
        String dq="SELECT multiplier FROM destination WHERE dest_id=?";
        PreparedStatement destPs =con.prepareStatement(dq);        
                          destPs.setInt(1, destId);
        ResultSet destMulRs = destPs.executeQuery();
        if(!destMulRs.next())
        {
             System.out.println("invalid destination id");
        }
        double multiplier = destMulRs.getDouble("multiplier");

        // Passenger count
        System.out.print("Number of Adults: ");
        int adults = sc.nextInt();

        System.out.print("Number of Children: ");
        int children = sc.nextInt();

        int adultPrice = (int) (basePrice * multiplier);
        int childPrice = adultPrice / 2;
        
    	
          

        // Insert adults
        String aq= "INSERT INTO adult_passenger " 
                  +"(name, age, train_id, dest_id) " 
                  +"VALUES ( ?, ?, ?, ?)";
        PreparedStatement adultPs = con.prepareStatement(aq);     
        for (int i = 1; i <= adults; i++) {
            System.out.println("Adult " + i + " Name: ");
            String name = sc.next();
            System.out.print("Age: ");
            int age = sc.nextInt();
            adultPs.setString(1, name);
            adultPs.setInt(2, age);
            adultPs.setInt(3, trainId);
            adultPs.setInt(4, destId);
            adultPs.executeUpdate();
        }

        // Insert children
        String cq="INSERT INTO child_passenger " +
                "(name, age, train_id, dest_id) " +
                "VALUES ( ?, ?, ?, ?)";
        PreparedStatement childPs = con.prepareStatement(cq);

        for (int i = 1; i <= children; i++) {
            System.out.println("Child " + i + " Name: ");
            String name = sc.next();
            System.out.println("Age: ");
            int age = sc.nextInt(); 
            childPs.setString(1, name);
            childPs.setInt(4, age);
            childPs.setInt(2, trainId);
            childPs.setInt(3, destId);
            childPs.executeUpdate();
        }

        int total = (adults * adultPrice) + (children * childPrice);

        System.out.println("\n--- BOOKING SUCCESSFUL ---");
        System.out.println("Booking Person: " + bookingPerson);
        System.out.println("Adults   : " + adults + " x ₹" + adultPrice);
        System.out.println("Children : " + children + " x ₹" + childPrice);
        System.out.println("Total Amount: ₹" + total);
        System.out.println("\n-------HAPPY JOURNEY-------");
    }
}
