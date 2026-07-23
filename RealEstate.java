class RealEstate {

    static String customerName;
    static String propertyType;
    static String propertyLocation;
    static double propertyPrice;
    static String ownerName;
    static long mobileNumber;
    static String paymentMode;
    static boolean isPropertyBooked;

    public static boolean bookProperty(
            String cName,
            String pType,
            String pLocation,
            double pPrice,
            String oName,
            long phoneNumber,
            String payment,
            boolean booked) {

        boolean isPropertyBookingSuccessful = false;

        boolean isCustomerNameValid = false;
        boolean isPropertyTypeValid = false;
        boolean isPropertyLocationValid = false;
        boolean isPropertyPriceValid = false;
        boolean isOwnerNameValid = false;
        boolean isMobileNumberValid = false;
        boolean isPaymentModeValid = false;
        boolean isPropertyBookedValid = false;

        if (cName != null) {
            customerName = cName;
            isCustomerNameValid = true;
        } else {
            System.out.println("Invalid Customer Name");
        }

        if (pType != null) {
            propertyType = pType;
            isPropertyTypeValid = true;
        } else {
            System.out.println("Invalid Property Type");
        }

        if (pLocation != null) {
            propertyLocation = pLocation;
            isPropertyLocationValid = true;
        } else {
            System.out.println("Invalid Property Location");
        }

        if (pPrice != 0.0) {
            propertyPrice = pPrice;
            isPropertyPriceValid = true;
        } else {
            System.out.println("Invalid Property Price");
        }

        if (oName != null) {
            ownerName = oName;
            isOwnerNameValid = true;
        } else {
            System.out.println("Invalid Owner Name");
        }

        if (phoneNumber != 0) {
            mobileNumber = phoneNumber;
            isMobileNumberValid = true;
        } else {
            System.out.println("Invalid Mobile Number");
        }

        if (payment != null) {
            paymentMode = payment;
            isPaymentModeValid = true;
        } else {
            System.out.println("Invalid Payment Mode");
        }

        if (booked != false) {
            isPropertyBooked = booked;
            isPropertyBookedValid = true;
        } else {
            System.out.println("Property Booking Failed");
        }

        if (isCustomerNameValid &&
            isPropertyTypeValid &&
            isPropertyLocationValid &&
            isPropertyPriceValid &&
            isOwnerNameValid &&
            isMobileNumberValid &&
            isPaymentModeValid &&
            isPropertyBookedValid) {

            isPropertyBookingSuccessful = true;
            System.out.println("Property Booked Successfully");
        }

        return isPropertyBookingSuccessful;
    }

    public static void fetchPropertyBookingDetails() {

        System.out.println("Customer Name     : " + customerName);
        System.out.println("Property Type     : " + propertyType);
        System.out.println("Property Location : " + propertyLocation);
        System.out.println("Property Price    : " + propertyPrice);
        System.out.println("Owner Name        : " + ownerName);
        System.out.println("Mobile Number     : " + mobileNumber);
        System.out.println("Payment Mode      : " + paymentMode);
        System.out.println("Property Booked   : " + isPropertyBooked);
        System.out.println("-----------------------------------------");
    }
}