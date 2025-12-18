package railway;
import java.util.*;
public class ReservationSystem {
    Scanner sc = new Scanner(System.in);
    private List<Station> stations;
    private List<Train> trains;
    private List<Passenger> passengers;
    private List<Ticket> tickets;

    private int trainIdCounter;
    private int passengerIdCounter;
    private int ticketIdCounter;
    private int readIntInRange(String message, int min, int max) {
        int value;
        while (true) {
            System.out.println(message);

            if (sc.hasNextInt()) {
                value = sc.nextInt();
                sc.nextLine();

                if (value >= min && value <= max) {
                    return value;
                }
            } else {
                sc.nextLine();
            }

            System.out.println("Invalid input. Enter a number between " + min + " and " + max + ".");
        }
    }

    private boolean isValidName(String s, int min, int max, boolean allowDigits) {
        if (s == null) return false;
        s = s.trim();
        if (s.length() < min || s.length() > max) return false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ') continue;
            if (Character.isLetter(c)) continue;
            if (allowDigits && Character.isDigit(c)) continue;
            return false;
        }
        return true;
    }

    void addTrain(){
        String name, source, destination;
        int totalSeats;
        while (true) {
            System.out.println("Enter Train Name:");
            name = sc.nextLine();
            if (isValidName(name, 3, 40, true)) break;
            System.out.println("Invalid train name.");
        }

        while (true) {
            System.out.println("Enter Source Name:");
            source = sc.nextLine();
            if (isValidName(source, 2, 30, false)) break;
            System.out.println("Invalid source name.");
        }

        while (true) {
            System.out.println("Enter Destination Name:");
            destination = sc.nextLine();

            if (!destination.equalsIgnoreCase(source) &&
                    isValidName(destination, 2, 30, false)) {
                break;
            }

            System.out.println("Destination must be valid and different from source.");
        }

            totalSeats = readIntInRange("Enter Total Seats:", 1, 2000);

Train  train = new Train(trainIdCounter,name,source,destination,totalSeats,totalSeats);
trains.add(train);
trainIdCounter++;
        System.out.println("Train added successfully with ID: " + train.getTrainId());
    }
    void viewTrain(){

      if(trains.isEmpty()){
          System.out.println("No trains available");
          return;
      }

      for(Train train: trains){
          System.out.println(train);
      }

    }
    void bookTicket(){
        if (trains.isEmpty()) {
           viewTrain();
            return;
        }
        System.out.println("Here are all the trains: ");
          viewTrain();

        int id = readIntInRange("Enter Train ID:", 1, Integer.MAX_VALUE);

Train currentTrain = null;
for(Train train: trains){
    if(train.getTrainId()==id){
        currentTrain = train;
        break;
    }
}
if(currentTrain==null){
    System.out.println("Invalid train ID");
    return;
}
if(currentTrain.getAvailableSeats()<=0 ){
    System.out.println("No seat available");
    return;
}
//passenger detail
        int age; String name; char gender;
        while(true) {
            System.out.println("Enter passenger's name: ");
            name = sc.nextLine();
            if(isValidName(name,3,40,false))break;
            System.out.println("Invalid passenger's name.");
        }
        age = readIntInRange("Enter passenger age:", 1, 120);

        while (true) {
            System.out.println("Enter passenger's gender (M/F/O): ");
            String g = sc.nextLine().trim();

            if (g.length() == 1) {
                gender = Character.toUpperCase(g.charAt(0));
                if (gender == 'M' || gender == 'F' || gender == 'O') break;
            }

            System.out.println("Invalid passenger's gender.");
        }

        Passenger passenger = new Passenger(passengerIdCounter,name,age,gender);
passengers.add(passenger);
passengerIdCounter++;

        int seatNumber = currentTrain.getTotalSeats() - currentTrain.getAvailableSeats() + 1;
        currentTrain.setAvailableSeats(currentTrain.getAvailableSeats() - 1);

        Ticket ticket = new Ticket(
                ticketIdCounter,
                ticketIdCounter,
                currentTrain.getTrainId(),
                passenger.getPassengerId(),
                seatNumber,
                "CONFIRMED",
                500.0,
                "N/A"
        );

        tickets.add(ticket);
        ticketIdCounter++;

        System.out.println("Ticket booked successfully!");
        System.out.println(ticket);

    }
    void cancelTicket(){
System.out.println("Enter ticket no: ");
int id = readIntInRange("Enter Ticket ID:", 1, Integer.MAX_VALUE);
Ticket currTicket = null;
for(Ticket ticket : tickets){
    if(ticket.getTicketId()==id) {
        currTicket = ticket;
        break;
    }
}
if(currTicket==null){
    System.out.println("Invalid ticket ID");
    return;
}
if(currTicket.getStatus().equals("CANCELLED")){
    System.out.println("Ticket already cancelled!");
    return;
}
currTicket.setStatus("CANCELLED");
int train_id = currTicket.getTrainId();
for(Train train : trains){
    if(train.getTrainId()==train_id){
         train.setAvailableSeats(train.getAvailableSeats() + 1);
         break;
    }
}
System.out.println("Ticket successfully canceled.!");
    }
    void exit(){
System.out.println("Thank you for using Railway System\n");
    }

ReservationSystem(){
stations = new ArrayList<>();
trains = new ArrayList<>();
passengers = new ArrayList<>();
tickets = new ArrayList<>();

    trainIdCounter = 1;
    passengerIdCounter = 1;
    ticketIdCounter = 1;
}




}
