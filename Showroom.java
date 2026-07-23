class Showroom {

    static String customerName;
    static String vehicleBrand;
    static String vehicleModel;
    static String vehicleColor;
    static double vehiclePrice;
    static long mobileNumber;
    static String paymentMode;
    static boolean isVehicleBooked;

    public static boolean bookVehicle(
            String cName,
            String brand,
            String model,
            String color,
            double price,
            long phoneNumber,
            String payment,
            boolean booked) {

        boolean isVehicleBookingSuccessful = false;

        boolean isCustomerNameValid = false;
        boolean isVehicleBrandValid = false;
        boolean isVehicleModelValid = false;
        boolean isVehicleColorValid = false;
        boolean isVehiclePriceValid = false;
        boolean isMobileNumberValid = false;
        boolean isPaymentModeValid = false;
        boolean isVehicleBookedValid = false;

        if (cName != null) {
            customerName = cName;
            isCustomerNameValid = true;
        } else
            System.out.println("Invalid Customer Name");

        if (brand != null) {
            vehicleBrand = brand;
            isVehicleBrandValid = true;
        } else
            System.out.println("Invalid Vehicle Brand");

        if (model != null) {
            vehicleModel = model;
            isVehicleModelValid = true;
        } else
            System.out.println("Invalid Vehicle Model");

        if (color != null) {
            vehicleColor = color;
            isVehicleColorValid = true;
        } else
            System.out.println("Invalid Vehicle Color");

        if (price != 0.0) {
            vehiclePrice = price;
            isVehiclePriceValid = true;
        } else
            System.out.println("Invalid Vehicle Price");

        if (phoneNumber != 0) {
            mobileNumber = phoneNumber;
            isMobileNumberValid = true;
        } else
            System.out.println("Invalid Mobile Number");

        if (payment != null) {
            paymentMode = payment;
            isPaymentModeValid = true;
        } else
            System.out.println("Invalid Payment Mode");

        if (booked != false) {
            isVehicleBooked = booked;
            isVehicleBookedValid = true;
        } else
            System.out.println("Vehicle Booking Failed");

        if (isCustomerNameValid &&
            isVehicleBrandValid &&
            isVehicleModelValid &&
            isVehicleColorValid &&
            isVehiclePriceValid &&
            isMobileNumberValid &&
            isPaymentModeValid &&
            isVehicleBookedValid) {

            isVehicleBookingSuccessful = true;
            System.out.println("Vehicle Booking Successful");
        }

        return isVehicleBookingSuccessful;
    }

    public static void fetchVehicleBookingDetails() {

        System.out.println("Customer Name     : " + customerName);
        System.out.println("Vehicle Brand     : " + vehicleBrand);
        System.out.println("Vehicle Model     : " + vehicleModel);
        System.out.println("Vehicle Color     : " + vehicleColor);
        System.out.println("Vehicle Price     : " + vehiclePrice);
        System.out.println("Mobile Number     : " + mobileNumber);
        System.out.println("Payment Mode      : " + paymentMode);
        System.out.println("Vehicle Booked    : " + isVehicleBooked);
        System.out.println("------------------------------------------");
    }
}