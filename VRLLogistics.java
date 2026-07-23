class VRLLogistics {

    static String customerName;
    static String sourceLocation;
    static String destinationLocation;
    static String parcelType;
    static double parcelWeight;
    static double deliveryCharge;
    static long contactNumber;
    static boolean isParcelBooked;

    public static boolean createParcelBooking(
            String cName,
            String source,
            String destination,
            String pType,
            double weight,
            long mobile,
            double charge,
            boolean booked) {

        boolean isParcelBookingSuccessful = false;

        boolean isCustomerNameValid = false;
        boolean isSourceLocationValid = false;
        boolean isDestinationLocationValid = false;
        boolean isParcelTypeValid = false;
        boolean isParcelWeightValid = false;
        boolean isDeliveryChargeValid = false;
        boolean isContactNumberValid = false;
        boolean isParcelBookedValid = false;

        if (cName != null) {
            customerName = cName;
            isCustomerNameValid = true;
        } else {
            System.out.println("Invalid Customer Name");
        }

        if (source != null) {
            sourceLocation = source;
            isSourceLocationValid = true;
        } else {
            System.out.println("Invalid Source Location");
        }

        if (destination != null) {
            destinationLocation = destination;
            isDestinationLocationValid = true;
        } else {
            System.out.println("Invalid Destination Location");
        }

        if (pType != null) {
            parcelType = pType;
            isParcelTypeValid = true;
        } else {
            System.out.println("Invalid Parcel Type");
        }

        if (weight != 0.0) {
            parcelWeight = weight;
            isParcelWeightValid = true;
        } else {
            System.out.println("Invalid Parcel Weight");
        }

        if (mobile != 0) {
            contactNumber = mobile;
            isContactNumberValid = true;
        } else {
            System.out.println("Invalid Contact Number");
        }

        if (charge != 0.0) {
            deliveryCharge = charge;
            isDeliveryChargeValid = true;
        } else {
            System.out.println("Invalid Delivery Charge");
        }

        if (booked != false) {
            isParcelBooked = booked;
            isParcelBookedValid = true;
        } else {
            System.out.println("Parcel Booking Failed");
        }

        if (isCustomerNameValid &&
            isSourceLocationValid &&
            isDestinationLocationValid &&
            isParcelTypeValid &&
            isParcelWeightValid &&
            isDeliveryChargeValid &&
            isContactNumberValid &&
            isParcelBookedValid) {

            isParcelBookingSuccessful = true;
            System.out.println("Parcel Booked Successfully");
        }

        return isParcelBookingSuccessful;
    }

    public static void fetchParcelBookingDetails() {

        System.out.println("Customer Name      : " + customerName);
        System.out.println("Source Location    : " + sourceLocation);
        System.out.println("Destination        : " + destinationLocation);
        System.out.println("Parcel Type        : " + parcelType);
        System.out.println("Parcel Weight      : " + parcelWeight);
        System.out.println("Delivery Charge    : " + deliveryCharge);
        System.out.println("Contact Number     : " + contactNumber);
        System.out.println("Parcel Booked      : " + isParcelBooked);
        System.out.println("--------------------------------------");
    }
}