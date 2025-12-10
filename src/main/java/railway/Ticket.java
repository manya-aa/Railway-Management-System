package railway;

public class Ticket {
   private int ticketId;
   private int bookingId;
   private int trainId;
   private int passengerId;
   private int seatNumber;
   private String status ;
   private double fareAmount;
   private String dateOfJourney;

   Ticket(){
       ticketId=0;
       bookingId=0;
       trainId=0;
       passengerId=0;
       seatNumber=0;
       status="UNKNOWN";
       fareAmount=0.0;
       dateOfJourney="NIL";
   }

   Ticket(int ticketId, int bookingId, int trainId, int passengerId, int seatNumber, String status, double fareAmount, String dateOfJourney){
       this.ticketId=ticketId;
       this.bookingId=bookingId;
       this.trainId=trainId;
       this.passengerId=passengerId;
       this.seatNumber=seatNumber;
       this.status=status;
       this.fareAmount=fareAmount;
       this.dateOfJourney=dateOfJourney;
   }


}
