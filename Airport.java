class Airport {

    static String passengerName;
    static String flightNumber;
    static String source;
    static String destination;
    static String seatNumber;
    static long passportNumber;
    static double ticketPrice;
    static boolean isTicketBooked;

    public static boolean createFlightBooking(
            String pName,
            String fNumber,
            String from,
            String to,
            String seat,
            long passportNo,
            double price,
            boolean booked) {

        boolean isFlightBookingSuccessful = false;

        boolean isPassengerNameValid = false;
        boolean isFlightNumberValid = false;
        boolean isSourceValid = false;
        boolean isDestinationValid = false;
        boolean isSeatNumberValid = false;
        boolean isPassportNumberValid = false;
        boolean isTicketPriceValid = false;
        boolean isTicketBookedValid = false;

        if (pName != null) {
            passengerName = pName;
            isPassengerNameValid = true;
        } else {
            System.out.println("Invalid Passenger Name");
        }

        if (fNumber != null) {
            flightNumber = fNumber;
            isFlightNumberValid = true;
        } else {
            System.out.println("Invalid Flight Number");
        }

        if (from != null) {
            source = from;
            isSourceValid = true;
        } else {
            System.out.println("Invalid Source");
        }

        if (to != null) {
            destination = to;
            isDestinationValid = true;
        } else {
            System.out.println("Invalid Destination");
        }

        if (seat != null) {
            seatNumber = seat;
            isSeatNumberValid = true;
        } else {
            System.out.println("Invalid Seat Number");
        }

        if (passportNo != 0) {
            passportNumber = passportNo;
            isPassportNumberValid = true;
        } else {
            System.out.println("Invalid Passport Number");
        }

        if (price != 0.0) {
            ticketPrice = price;
            isTicketPriceValid = true;
        } else {
            System.out.println("Invalid Ticket Price");
        }

        if (booked != false) {
            isTicketBooked = booked;
            isTicketBookedValid = true;
        } else {
            System.out.println("Flight Ticket Booking Failed");
        }

        if (isPassengerNameValid &&
            isFlightNumberValid &&
            isSourceValid &&
            isDestinationValid &&
            isSeatNumberValid &&
            isPassportNumberValid &&
            isTicketPriceValid &&
            isTicketBookedValid) {

            isFlightBookingSuccessful = true;
            System.out.println("Flight Ticket Booked Successfully");
        }

        return isFlightBookingSuccessful;
    }

    public static void fetchFlightBookingDetails() {

        System.out.println("Passenger Name : " + passengerName);
        System.out.println("Flight Number  : " + flightNumber);
        System.out.println("Source         : " + source);
        System.out.println("Destination    : " + destination);
        System.out.println("Seat Number    : " + seatNumber);
        System.out.println("Passport No    : " + passportNumber);
        System.out.println("Ticket Price   : " + ticketPrice);
        System.out.println("Ticket Booked  : " + isTicketBooked);
        System.out.println("---------------------------------------");
    }
}