class AmusementPark {

    static String visitorName;
    static int ticketNumber;
    static String rideName;
    static int numberOfPersons;
    static double ticketPrice;
    static String paymentMode;
    static long mobileNumber;
    static boolean isTicketBooked;

    public static boolean bookTicket(
            String vName,
            int tNumber,
            String rName,
            int persons,
            double price,
            String payment,
            long phoneNumber,
            boolean booked) {

       boolean isEntryBooked=false;
	   
	   boolean isVisitorNameValid=false;
	   boolean isTicketNumberValid=false;
	   boolean isRideNameValid=false;
	   boolean isNumberOfPersonsValid=false;
	   boolean isTicketPriceValid=false;
	   boolean isPaymentModeValid=false;
	   boolean isMobileNumberValid=false;
	   boolean isTicketBookedValid=false;
	   
	   
      if(vName!=null){
        visitorName = vName;
		isVisitorNameValid=true;
	  }else System.out.println("invalid Visitor Name");
	  
	  if(tNumber!=0){
        ticketNumber = tNumber;
		isTicketNumberValid=true;
	  }else System.out.println("invalid Ticket Number");
	  
	  
	  if(rName!=null){
        rideName = rName;
		isRideNameValid=true;
	  }else System.out.println("invalid Ride Name");
	  
	  if(persons!=0){
        numberOfPersons = persons;
		isNumberOfPersonsValid=true;
	  }else System.out.println("invalid Number Of Persons ");
        
        if(price!=0.0){		
        ticketPrice = price;
		isTicketPriceValid=true;
	  }else System.out.println("invalid Ticket Price");
	  
		if(payment!=null){
        paymentMode = payment;
		isPaymentModeValid=true;
		
	  }else System.out.println("invalid Payment Mode");
	  
		if(phoneNumber!=0){
        mobileNumber = phoneNumber;
		isMobileNumberValid=true;
	  }else System.out.println("invalid Mobile Number");
		
         if(booked!=false){
        isTicketBooked = booked;
	isTicketBookedValid=true;
	  }else System.out.println("Amusement Park Booking Failed");
	  
	  if(isVisitorNameValid&&isTicketNumberValid&&isRideNameValid&&isNumberOfPersonsValid&&
	   isTicketPriceValid&&isPaymentModeValid&&isMobileNumberValid&&isTicketBookedValid){
		   isEntryBooked=true;
		   System.out.println("Entry Booking Successful");
	   }
	
        return isEntryBooked;
    }

    public static void fetchTicketDetails() {

        System.out.println("Visitor Name      : " + visitorName);
        System.out.println("Ticket Number     : " + ticketNumber);
        System.out.println("Ride Name         : " + rideName);
        System.out.println("Number of Persons : " + numberOfPersons);
        System.out.println("Ticket Price      : " + ticketPrice);
        System.out.println("Payment Mode      : " + paymentMode);
        System.out.println("Mobile Number     : " + mobileNumber);
        System.out.println("Ticket Booked     : " + isTicketBooked);
        System.out.println("---------------------------------------");
    }
}