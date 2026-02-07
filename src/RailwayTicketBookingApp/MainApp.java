package RailwayTicketBookingApp;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            AdminService AS = new AdminService();
            UserService US = new UserService();
            BookingService BS = new BookingService();
            TrainDAO TD=new TrainDAO();

            while (true) {
                System.out.println("\n===== RAILWAY TICKET BOOKING =====");
                System.out.println("1. Admin Login");
                System.out.println("2. User Login");
                System.out.println("3. Exit");
                System.out.print("Choose option: ");

                int option = Integer.parseInt(sc.nextLine());

                switch (option) {

                    //  ADMIN LOGIN 
                    case 1:
                        System.out.print("Admin Username: ");
                        String adminUser = sc.nextLine();

                        System.out.print("Admin Password: ");
                        String adminPass = sc.nextLine();

                        if (!AS.login(adminUser, adminPass)) {
                            System.out.println(" Invalid admin credentials");
                            break;
                        }

                        System.out.println("Admin login successful");

                        while (true) {
                            System.out.println("\n===== ADMIN MENU =====");
                            System.out.println("1.view train");
                            System.out.println("2. Add Train");
                            System.out.println("3. Logout");
                            System.out.print("Choice: ");

                            int adminChoice = Integer.parseInt(sc.nextLine());

                            switch (adminChoice) {
                                case 1:
                                     TD.viewTrains();
                                     break;
                                case 2:
                                	 System.out.print("Ticket Id: ");
                                     int id = Integer.parseInt(sc.nextLine());
                                     
                                    System.out.print("Train Name: ");
                                    String name = sc.nextLine();

                                    System.out.print("Train Type: ");
                                    String type = sc.nextLine();

                                    System.out.print("Ticket Price: ");
                                    int price = Integer.parseInt(sc.nextLine());

                                    System.out.print("Total Seats: ");
                                    int seats = Integer.parseInt(sc.nextLine());

                                    TD.addTrain(id,name, type, price, seats);
                                    break;

                                case 3:
                                    System.out.println("Admin logged out");
                                    break;

                                default:
                                    System.out.println("Invalid choice");
                            }

                            if (adminChoice == 3) 
                            	{
                            	System.exit(0);
                            	}break;
                        }
                       

                    // ================= USER LOGIN =================
                    case 2:
                        System.out.print("Username: ");
                        String user = sc.nextLine();

                        System.out.print("Password: ");
                        String pass = sc.nextLine();

                        if (!US.login(user, pass)) {
                            System.out.println("Invalid user credentials");
                            break;
                        }

                        System.out.println("User login successful");

                        while (true) {
                            System.out.println("\n===== USER MENU =====");
                            System.out.println("1. View Trains");
                            System.out.println("2. Book Ticket");
                            System.out.println("3. Logout");
                            System.out.print("Choice: ");

                            int userChoice = Integer.parseInt(sc.nextLine());

                            switch (userChoice) {
                                case 1:
                                    TD.viewTrains();
                                    break;

                                case 2:
                                    BS.bookTicket();
                                    break;

                                case 3:
                                    System.out.println("User logged out");
                                    break;

                                default:
                                    System.out.println("Invalid choice");
                            }

                            if (userChoice == 3) 
                            	{
                            	System.exit(0);
                            	}break;
                        }
                        break;

                    // ================= EXIT =================
                    case 3:
                        System.out.println("Goodbye");
                        System.exit(0);

                    default:
                        System.out.println("Invalid option");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
