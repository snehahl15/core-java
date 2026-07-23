class RailwayStation {

    static String passengerName;
    static String trainName;
    static int trainNumber;
    static String sourceStation;
    static String destinationStation;
    static String coachType;
    static double ticketFare;
    static boolean isTicketBooked;
    static boolean isRailwayTicketBooked;

    public static boolean createTicketBooking(
            String pName,
            String tName,
            int tNumber,
            String source,
            String destination,
            String coach,
            double fare,
            boolean booked) {

        boolean isPassengerNameValid = false;
        boolean isTrainNameValid = false;
        boolean isTrainNumberValid = false;
        boolean isSourceStationValid = false;
        boolean isDestinationValid = false;
        boolean isCoachTypeValid = false;
        boolean isTicketFareValid = false;
        boolean isTicketBookedValid = false;

        if (pName != null) {
            passengerName = pName;
            isPassengerNameValid = true;
        } else {
            System.out.println("Invalid Passenger Name");
        }

        if (tName != null) {
            trainName = tName;
            isTrainNameValid = true;
        } else {
            System.out.println("Invalid Train Name");
        }

        if (tNumber != 0) {
            trainNumber = tNumber;
            isTrainNumberValid = true;
        } else {
            System.out.println("Invalid Train Number");
        }

        if (source != null) {
            sourceStation = source;
            isSourceStationValid = true;
        } else {
            System.out.println("Invalid Source Station");
        }

        if (destination != null) {
            destinationStation = destination;
            isDestinationValid = true;
        } else {
            System.out.println("Invalid Destination Station");
        }

        if (coach != null) {
            coachType = coach;
            isCoachTypeValid = true;
        } else {
            System.out.println("Invalid Coach Type");
        }

        if (fare != 0.0) {
            ticketFare = fare;
            isTicketFareValid = true;
        } else {
            System.out.println("Invalid Ticket Fare");
        }

        if (booked) {
            isTicketBooked = booked;
            isTicketBookedValid = true;
        } else {
            System.out.println("Invalid Ticket Booked");
        }

        if (isPassengerNameValid &&
            isTrainNameValid &&
            isTrainNumberValid &&
            isSourceStationValid &&
            isDestinationValid &&
            isCoachTypeValid &&
            isTicketFareValid &&
            isTicketBookedValid) {

            isRailwayTicketBooked = true;
        } else {
            isRailwayTicketBooked = false;
        }

        return isRailwayTicketBooked;
    }

    public static void fetchTicketBookingDetails() {

        System.out.println("Passenger Name      : " + passengerName);
        System.out.println("Train Name          : " + trainName);
        System.out.println("Train Number        : " + trainNumber);
        System.out.println("Source Station      : " + sourceStation);
        System.out.println("Destination Station : " + destinationStation);
        System.out.println("Coach Type          : " + coachType);
        System.out.println("Ticket Fare         : " + ticketFare);
        System.out.println("Ticket Booked       : " + isTicketBooked);
        System.out.println("----------------------------------------");
    }

    public static void displayTicketBooking() {

        if (isRailwayTicketBooked) {
            System.out.println("Ticket Booking Successful");
            fetchTicketBookingDetails();
        } else {
            System.out.println("Ticket Booking Failed");
        }
    }
}