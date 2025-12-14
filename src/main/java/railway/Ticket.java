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

    public int getTicketId() {
        return ticketId;
    }

    public void setTicketId(int ticketId) {
        this.ticketId = ticketId;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public int getTrainId() {
        return trainId;
    }

    public void setTrainId(int trainId) {
        this.trainId = trainId;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public void setPassengerId(int passengerId) {
        this.passengerId = passengerId;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getFareAmount() {
        return fareAmount;
    }

    public void setFareAmount(double fareAmount) {
        this.fareAmount = fareAmount;
    }

    public String getDateOfJourney() {
        return dateOfJourney;
    }

    public void setDateOfJourney(String dateOfJourney) {
        this.dateOfJourney = dateOfJourney;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "ticketId=" + ticketId +
                ", bookingId=" + bookingId +
                ", trainId=" + trainId +
                ", passengerId=" + passengerId +
                ", seatNumber=" + seatNumber +
                ", status='" + status + '\'' +
                ", fareAmount=" + fareAmount +
                ", dateOfJourney='" + dateOfJourney + '\'' +
                '}';
    }
}
