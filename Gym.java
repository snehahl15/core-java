class Gym {

    static String memberName;
    static String membershipId;
    static int age;
    static String membershipType;
    static String trainerName;
    static long mobileNumber;
    static double membershipFee;
    static boolean isMembershipCreated;

    public static boolean createGymMembership(
            String mName,
            String mId,
            int memberAge,
            String mType,
            String tName,
            long phoneNumber,
            double fee,
            boolean created) {

        boolean isGymMembershipCreated = false;

        boolean isMemberNameValid = false;
        boolean isMembershipIdValid = false;
        boolean isAgeValid = false;
        boolean isMembershipTypeValid = false;
        boolean isTrainerNameValid = false;
        boolean isMobileNumberValid = false;
        boolean isMembershipFeeValid = false;
        boolean isMembershipCreatedValid = false;

        if (mName != null) {
            memberName = mName;
            isMemberNameValid = true;
        } else {
            System.out.println("Invalid Member Name");
        }

        if (mId != null) {
            membershipId = mId;
            isMembershipIdValid = true;
        } else {
            System.out.println("Invalid Membership ID");
        }

        if (memberAge != 0) {
            age = memberAge;
            isAgeValid = true;
        } else {
            System.out.println("Invalid Age");
        }

        if (mType != null) {
            membershipType = mType;
            isMembershipTypeValid = true;
        } else {
            System.out.println("Invalid Membership Type");
        }

        if (tName != null) {
            trainerName = tName;
            isTrainerNameValid = true;
        } else {
            System.out.println("Invalid Trainer Name");
        }

        if (phoneNumber != 0) {
            mobileNumber = phoneNumber;
            isMobileNumberValid = true;
        } else {
            System.out.println("Invalid Mobile Number");
        }

        if (fee != 0.0) {
            membershipFee = fee;
            isMembershipFeeValid = true;
        } else {
            System.out.println("Invalid Membership Fee");
        }

        if (created != false) {
            isMembershipCreated = created;
            isMembershipCreatedValid = true;
        } else {
            System.out.println("Membership Not Created");
        }

        if (isMemberNameValid &&
            isMembershipIdValid &&
            isAgeValid &&
            isMembershipTypeValid &&
            isTrainerNameValid &&
            isMobileNumberValid &&
            isMembershipFeeValid &&
            isMembershipCreatedValid) {

            isGymMembershipCreated = true;
            System.out.println("Gym Membership Created Successfully");
        }

        return isGymMembershipCreated;
    }

    public static void fetchGymMembershipDetails() {

        System.out.println("Member Name        : " + memberName);
        System.out.println("Membership ID      : " + membershipId);
        System.out.println("Age                : " + age);
        System.out.println("Membership Type    : " + membershipType);
        System.out.println("Trainer Name       : " + trainerName);
        System.out.println("Mobile Number      : " + mobileNumber);
        System.out.println("Membership Fee     : " + membershipFee);
        System.out.println("Membership Created : " + isMembershipCreated);
        System.out.println("--------------------------------------");
    }
}