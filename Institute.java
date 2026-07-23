class Institute {

    static String studentName;
    static String courseName;
    static String instituteId;
    static String trainerName;
    static long mobileNumber;
    static double courseFee;
    static String batchTiming;
    static boolean isAdmissionDone;

    public static boolean createAdmission(
            String sName,
            String cName,
            String iId,
            String tName,
            long phoneNumber,
            double fee,
            String batch,
            boolean admitted) {

        boolean isAdmissionCreated = false;

        boolean isStudentNameValid = false;
        boolean isCourseNameValid = false;
        boolean isInstituteIdValid = false;
        boolean isTrainerNameValid = false;
        boolean isMobileNumberValid = false;
        boolean isCourseFeeValid = false;
        boolean isBatchTimingValid = false;
        boolean isAdmissionDoneValid = false;

        if (sName != null) {
            studentName = sName;
            isStudentNameValid = true;
        } else {
            System.out.println("Invalid Student Name");
        }

        if (cName != null) {
            courseName = cName;
            isCourseNameValid = true;
        } else {
            System.out.println("Invalid Course Name");
        }

        if (iId != null) {
            instituteId = iId;
            isInstituteIdValid = true;
        } else {
            System.out.println("Invalid Institute ID");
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
            courseFee = fee;
            isCourseFeeValid = true;
        } else {
            System.out.println("Invalid Course Fee");
        }

        if (batch != null) {
            batchTiming = batch;
            isBatchTimingValid = true;
        } else {
            System.out.println("Invalid Batch Timing");
        }

        if (admitted != false) {
            isAdmissionDone = admitted;
            isAdmissionDoneValid = true;
        } else {
            System.out.println("Admission Not Done");
        }

        if (isStudentNameValid &&
            isCourseNameValid &&
            isInstituteIdValid &&
            isTrainerNameValid &&
            isMobileNumberValid &&
            isCourseFeeValid &&
            isBatchTimingValid &&
            isAdmissionDoneValid) {

            isAdmissionCreated = true;
            System.out.println("Admission Created Successfully");
        }

        return isAdmissionCreated;
    }

    public static void fetchAdmissionDetails() {

        System.out.println("Student Name      : " + studentName);
        System.out.println("Course Name       : " + courseName);
        System.out.println("Institute ID      : " + instituteId);
        System.out.println("Trainer Name      : " + trainerName);
        System.out.println("Mobile Number     : " + mobileNumber);
        System.out.println("Course Fee        : " + courseFee);
        System.out.println("Batch Timing      : " + batchTiming);
        System.out.println("Admission Status  : " + isAdmissionDone);
        System.out.println("-----------------------------------------");
    }
}