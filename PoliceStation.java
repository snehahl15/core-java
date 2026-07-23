class PoliceStation {

    static String complainantName;
    static String complaintId;
    static String complaintType;
    static String incidentLocation;
    static String complaintDate;
    static long mobileNumber;
    static String investigatingOfficer;
    static boolean isComplaintRegistered;

    public static boolean registerComplaint(
            String cName,
            String cId,
            String cType,
            String location,
            String date,
            long phoneNumber,
            String officerName,
            boolean registered) {

        boolean isComplaintRegistrationSuccessful = false;

        boolean isComplainantNameValid = false;
        boolean isComplaintIdValid = false;
        boolean isComplaintTypeValid = false;
        boolean isIncidentLocationValid = false;
        boolean isComplaintDateValid = false;
        boolean isMobileNumberValid = false;
        boolean isInvestigatingOfficerValid = false;
        boolean isComplaintRegisteredValid = false;

        if (cName != null) {
            complainantName = cName;
            isComplainantNameValid = true;
        } else {
            System.out.println("Invalid Complainant Name");
        }

        if (cId != null) {
            complaintId = cId;
            isComplaintIdValid = true;
        } else {
            System.out.println("Invalid Complaint ID");
        }

        if (cType != null) {
            complaintType = cType;
            isComplaintTypeValid = true;
        } else {
            System.out.println("Invalid Complaint Type");
        }

        if (location != null) {
            incidentLocation = location;
            isIncidentLocationValid = true;
        } else {
            System.out.println("Invalid Incident Location");
        }

        if (date != null) {
            complaintDate = date;
            isComplaintDateValid = true;
        } else {
            System.out.println("Invalid Complaint Date");
        }

        if (phoneNumber != 0) {
            mobileNumber = phoneNumber;
            isMobileNumberValid = true;
        } else {
            System.out.println("Invalid Mobile Number");
        }

        if (officerName != null) {
            investigatingOfficer = officerName;
            isInvestigatingOfficerValid = true;
        } else {
            System.out.println("Invalid Investigating Officer");
        }

        if (registered != false) {
            isComplaintRegistered = registered;
            isComplaintRegisteredValid = true;
        } else {
            System.out.println("Complaint Registration Failed");
        }

        if (isComplainantNameValid &&
            isComplaintIdValid &&
            isComplaintTypeValid &&
            isIncidentLocationValid &&
            isComplaintDateValid &&
            isMobileNumberValid &&
            isInvestigatingOfficerValid &&
            isComplaintRegisteredValid) {

            isComplaintRegistrationSuccessful = true;
            System.out.println("Complaint Registered Successfully");
        }

        return isComplaintRegistrationSuccessful;
    }

    public static void fetchComplaintDetails() {

        System.out.println("Complainant Name      : " + complainantName);
        System.out.println("Complaint ID          : " + complaintId);
        System.out.println("Complaint Type        : " + complaintType);
        System.out.println("Incident Location     : " + incidentLocation);
        System.out.println("Complaint Date        : " + complaintDate);
        System.out.println("Mobile Number         : " + mobileNumber);
        System.out.println("Investigating Officer : " + investigatingOfficer);
        System.out.println("Complaint Registered  : " + isComplaintRegistered);
        System.out.println("-----------------------------------------");
    }
}