class RTO {

    static String applicantName;
    static String licenceNumber;
    static int age;
    static String vehicleType;
    static String address;
    static long mobileNumber;
    static double licenceFee;
    static boolean isLicenceCreated;

    public static boolean createDrivingLicence(
            String aName,
            String lNumber,
            int applicantAge,
            String vType,
            String applicantAddress,
            long phoneNumber,
            double fee,
            boolean created) {

        boolean isDrivingLicenceCreated = false;

        boolean isApplicantNameValid = false;
        boolean isLicenceNumberValid = false;
        boolean isAgeValid = false;
        boolean isVehicleTypeValid = false;
        boolean isAddressValid = false;
        boolean isMobileNumberValid = false;
        boolean isLicenceFeeValid = false;
        boolean isLicenceCreatedValid = false;

        if (aName != null) {
            applicantName = aName;
            isApplicantNameValid = true;
        } else {
            System.out.println("Invalid Applicant Name");
        }

        if (lNumber != null) {
            licenceNumber = lNumber;
            isLicenceNumberValid = true;
        } else {
            System.out.println("Invalid Licence Number");
        }

        if (applicantAge != 0) {
            age = applicantAge;
            isAgeValid = true;
        } else {
            System.out.println("Invalid Age");
        }

        if (vType != null) {
            vehicleType = vType;
            isVehicleTypeValid = true;
        } else {
            System.out.println("Invalid Vehicle Type");
        }

        if (applicantAddress != null) {
            address = applicantAddress;
            isAddressValid = true;
        } else {
            System.out.println("Invalid Address");
        }

        if (phoneNumber != 0) {
            mobileNumber = phoneNumber;
            isMobileNumberValid = true;
        } else {
            System.out.println("Invalid Mobile Number");
        }

        if (fee != 0.0) {
            licenceFee = fee;
            isLicenceFeeValid = true;
        } else {
            System.out.println("Invalid Licence Fee");
        }

        if (created != false) {
            isLicenceCreated = created;
            isLicenceCreatedValid = true;
        } else {
            System.out.println("Driving Licence Creation Failed");
        }

        if (isApplicantNameValid &&
            isLicenceNumberValid &&
            isAgeValid &&
            isVehicleTypeValid &&
            isAddressValid &&
            isMobileNumberValid &&
            isLicenceFeeValid &&
            isLicenceCreatedValid) {

            isDrivingLicenceCreated = true;
            System.out.println("Driving Licence Created Successfully");
        }

        return isDrivingLicenceCreated;
    }

    public static void fetchDrivingLicenceDetails() {

        System.out.println("Applicant Name      : " + applicantName);
        System.out.println("Licence Number      : " + licenceNumber);
        System.out.println("Age                 : " + age);
        System.out.println("Vehicle Type        : " + vehicleType);
        System.out.println("Address             : " + address);
        System.out.println("Mobile Number       : " + mobileNumber);
        System.out.println("Licence Fee         : " + licenceFee);
        System.out.println("Licence Created     : " + isLicenceCreated);
        System.out.println("----------------------------------------");
    }
}