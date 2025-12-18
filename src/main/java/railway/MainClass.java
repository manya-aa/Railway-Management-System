package railway;
import java.util.*;
public class MainClass {

    public static void main (String[] args){
       Scanner sc=new Scanner(System.in);
       ReservationSystem rs = new ReservationSystem();
       System.out.println("******************WELCOME! TO OUR RAILWAY******************");

       while(true) {
           System.out.println("Select Portal ");
           System.out.println("1. Admin Portal");
           System.out.println("2. User Portal");
           System.out.println("3. Exit");

           int choice = sc.nextInt();
           sc.nextLine();
           switch (choice) {
               case 1:
                  adminPortal(rs,sc);
                   break;
               case 2:
                   userPortal(rs,sc);
                   break;
               case 3:
                   return;
               default:
                   System.out.println("Wrong choice");
           }
       }


    }
 static void adminPortal(ReservationSystem rs,Scanner sc){
while(true) {
    System.out.println("Select your choice");
    System.out.println("1. Add Train");
    System.out.println("2. View Train");
    System.out.println("3. Back");

    int choice = sc.nextInt();
    sc.nextLine();
    switch (choice) {
        case 1:
            rs.addTrain();
            break;
        case 2:
            rs.viewTrain();
            break;
        case 3:
            return;
        default:
            System.out.println("Invalid choice.");
    }
}
 }

static void userPortal(ReservationSystem rs,Scanner sc){
        while(true) {
            System.out.println("Select your choice");

            System.out.println("1. View Train");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. Back");

            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    rs.viewTrain();
                    break;
                case 2:
                    rs.bookTicket();
                    break;
                case 3:
                    rs.cancelTicket();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }

}

}
