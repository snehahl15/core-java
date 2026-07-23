class Hotel {

    static String customerName;
    static long mobileNumber;
    static String email;
    static String roomType;
    static int roomNumber;
    static int numberOfDays;
    static double roomRent;
    static String paymentMethod;
    static boolean isRoomBooked;

    public static boolean createHotelBooking(
            String customer,
            long mobile,
            String mail,
            String room,
            int roomNo,
            int days,
            double rent,
            String payment) {

        boolean isHotelBookingSuccessful = false;

        boolean isCustomerNameValid = false;
        boolean isMobileNumberValid = false;
        boolean isEmailValid = false;
        boolean isRoomTypeValid = false;
        boolean isRoomNumberValid = false;
        boolean isNumberOfDaysValid = false;
        boolean isRoomRentValid = false;
        boolean isPaymentMethodValid = false;

        if (customer != null) {
            customerName = customer;
            isCustomerNameValid = true;
        } else {
            System.out.println("Invalid Customer Name");
        }

        if (mobile != 0) {
            mobileNumber = mobile;
            isMobileNumberValid = true;
        } else {
            System.out.println("Invalid Mobile Number");
        }

        if (mail != null) {
            email = mail;
            isEmailValid = true;
        } else {
            System.out.println("Invalid Email");
        }

        if (room != null) {
            roomType = room;
            isRoomTypeValid = true;
        } else {
            System.out.println("Invalid Room Type");
        }

        if (roomNo != 0) {
            roomNumber = roomNo;
            isRoomNumberValid = true;
        } else {
            System.out.println("Invalid Room Number");
        }

        if (days != 0) {
            numberOfDays = days;
            isNumberOfDaysValid = true;
        } else {
            System.out.println("Invalid Number Of Days");
        }

        if (rent != 0.0) {
            roomRent = rent;
            isRoomRentValid = true;
        } else {
            System.out.println("Invalid Room Rent");
        }

        if (payment != null) {
            paymentMethod = payment;
            isPaymentMethodValid = true;
        } else {
            System.out.println("Invalid Payment Method");
        }

        if (isCustomerNameValid &&
            isMobileNumberValid &&
            isEmailValid &&
            isRoomTypeValid &&
            isRoomNumberValid &&
            isNumberOfDaysValid &&
            isRoomRentValid &&
            isPaymentMethodValid) {

            isRoomBooked = true;
            isHotelBookingSuccessful = true;
            System.out.println("Hotel Room Booked Successfully");
        } else {
            isRoomBooked = false;
            System.out.println("Hotel Room Booking Failed");
        }

        return isHotelBookingSuccessful;
    }

    public static void fetchHotelBookingDetails() {

        System.out.println("Customer Name  : " + customerName);
        System.out.println("Mobile Number  : " + mobileNumber);
        System.out.println("Email ID       : " + email);
        System.out.println("Room Type      : " + roomType);
        System.out.println("Room Number    : " + roomNumber);
        System.out.println("Number of Days : " + numberOfDays);
        System.out.println("Room Rent      : " + roomRent);
        System.out.println("Payment Method : " + paymentMethod);
        System.out.println("Room Booked    : " + isRoomBooked);
        System.out.println("-----------------------------------------");
    }
}