class Temple {

    static String devoteeName;
    static String templeName;
    static String deityName;
    static String darshanType;
    static int numberOfPersons;
    static double donationAmount;
    static String paymentMode;
    static boolean isDarshanBooked;

    public static boolean bookDarshan(
            String dName,
            String tName,
            String deity,
            String dType,
            int persons,
            double donation,
            String payment,
            boolean booked) {

        boolean isCreated = false;

        boolean isDevoteeNameValid = false;
        boolean isTempleNameValid = false;
        boolean isDeityNameValid = false;
        boolean isDarshanTypeValid = false;
        boolean isNumberOfPersonsValid = false;
        boolean isDonationAmountValid = false;
        boolean isPaymentModeValid = false;
        boolean isDarshanBookedValid = false;

        if (dName != null) {
            devoteeName = dName;
            isDevoteeNameValid = true;
        } else {
            System.out.println("Invalid Devotee Name");
        }

        if (tName != null) {
            templeName = tName;
            isTempleNameValid = true;
        } else {
            System.out.println("Invalid Temple Name");
        }

        if (deity != null) {
            deityName = deity;
            isDeityNameValid = true;
        } else {
            System.out.println("Invalid Deity Name");
        }

        if (dType != null) {
            darshanType = dType;
            isDarshanTypeValid = true;
        } else {
            System.out.println("Invalid Darshan Type");
        }

        if (persons != 0) {
            numberOfPersons = persons;
            isNumberOfPersonsValid = true;
        } else {
            System.out.println("Invalid Number Of Persons");
        }

        if (donation != 0.0) {
            donationAmount = donation;
            isDonationAmountValid = true;
        } else {
            System.out.println("Invalid Donation Amount");
        }

        if (payment != null) {
            paymentMode = payment;
            isPaymentModeValid = true;
        } else {
            System.out.println("Invalid Payment Mode");
        }

        if (booked != false) {
            isDarshanBooked = booked;
            isDarshanBookedValid = true;
        } else {
            System.out.println("Darshan Not Booked");
        }

        if (isDevoteeNameValid == true &&
            isTempleNameValid == true &&
            isDeityNameValid == true &&
            isDarshanTypeValid == true &&
            isNumberOfPersonsValid == true &&
            isDonationAmountValid == true &&
            isPaymentModeValid == true &&
            isDarshanBookedValid == true) {

            isCreated = true;
        }

        return isCreated;
    }

    public static void fetchDarshanDetails() {

        System.out.println("Devotee Name      : " + devoteeName);
        System.out.println("Temple Name       : " + templeName);
        System.out.println("Deity Name        : " + deityName);
        System.out.println("Darshan Type      : " + darshanType);
        System.out.println("Number of Persons : " + numberOfPersons);
        System.out.println("Donation Amount   : " + donationAmount);
        System.out.println("Payment Mode      : " + paymentMode);
        System.out.println("Darshan Booked    : " + isDarshanBooked);
        System.out.println("-------------------------------------------");
    }
}