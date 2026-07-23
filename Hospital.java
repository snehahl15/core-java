class Hospital {

    static String patientName;
    static int patientId;
    static int age;
    static String disease;
    static String doctorName;
    static long phoneNumber;
    static double consultationFee;
    static boolean isAdmitted;

    public static boolean createHospitalRecord(
            String pName,
            int pId,
            int patientAge,
            String illness,
            String dName,
            long mobile,
            double fee,
            boolean admitted) {

        boolean isHospitalRecordCreated = false;

        boolean isPatientNameValid = false;
        boolean isPatientIdValid = false;
        boolean isAgeValid = false;
        boolean isDiseaseValid = false;
        boolean isDoctorNameValid = false;
        boolean isPhoneNumberValid = false;
        boolean isConsultationFeeValid = false;
        boolean isAdmittedValid = false;

        if (pName != null) {
            patientName = pName;
            isPatientNameValid = true;
        } else {
            System.out.println("Invalid Patient Name");
        }

        if (pId != 0) {
            patientId = pId;
            isPatientIdValid = true;
        } else {
            System.out.println("Invalid Patient ID");
        }

        if (patientAge != 0) {
            age = patientAge;
            isAgeValid = true;
        } else {
            System.out.println("Invalid Age");
        }

        if (illness != null) {
            disease = illness;
            isDiseaseValid = true;
        } else {
            System.out.println("Invalid Disease");
        }

        if (dName != null) {
            doctorName = dName;
            isDoctorNameValid = true;
        } else {
            System.out.println("Invalid Doctor Name");
        }

        if (mobile != 0) {
            phoneNumber = mobile;
            isPhoneNumberValid = true;
        } else {
            System.out.println("Invalid Phone Number");
        }

        if (fee != 0.0) {
            consultationFee = fee;
            isConsultationFeeValid = true;
        } else {
            System.out.println("Invalid Consultation Fee");
        }

        if (admitted != false) {
            isAdmitted = admitted;
            isAdmittedValid = true;
        } else {
            System.out.println("Hospital Admission Failed");
        }

        if (isPatientNameValid &&
            isPatientIdValid &&
            isAgeValid &&
            isDiseaseValid &&
            isDoctorNameValid &&
            isPhoneNumberValid &&
            isConsultationFeeValid &&
            isAdmittedValid) {

            isHospitalRecordCreated = true;
            System.out.println("Hospital Record Created Successfully");
        }

        return isHospitalRecordCreated;
    }

    public static void fetchHospitalDetails() {

        System.out.println("Patient Name      : " + patientName);
        System.out.println("Patient ID        : " + patientId);
        System.out.println("Age               : " + age);
        System.out.println("Disease           : " + disease);
        System.out.println("Doctor Name       : " + doctorName);
        System.out.println("Phone Number      : " + phoneNumber);
        System.out.println("Consultation Fee  : " + consultationFee);
        System.out.println("Admitted          : " + isAdmitted);
        System.out.println("--------------------------------------");
    }
}