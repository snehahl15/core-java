class MobileRecharge {

    static String customerName;
    static long mobileNumber;
    static String operatorName;
    static double rechargeAmount;
    static String planValidity;
    static String paymentMode;
    static String transactionId;
    static boolean isRechargeSuccessful;

    public static boolean rechargeMobile(
            String cName,
            long phoneNumber,
            String operator,
            double amount,
            String validity,
            String payment,
            String txnId,
            boolean status) {

       boolean isMobileRechargeDone = false;
		boolean isCustomerNameValid=false;
		boolean isMobileNumberValid=false;
		boolean isOperatorNameValid=false;
		boolean isRechargeAmountValid=false;
		boolean isPlanValidityValid=false;
		boolean isPaymentModeValid=false;
		boolean isTransactionIDValid=false;
		boolean isRechargeSuccessfulValid=false;
		
         if(cName!=null){
        customerName = cName;
		isCustomerNameValid=true;
		 }else
			 System.out.println("invalid Customer Name");
		 
		 if(phoneNumber!=0){
        mobileNumber = phoneNumber;
		isMobileNumberValid=true;
		 }else
			  System.out.println("invalid Mobile Number ");
		  
		  if(operator!=null){
        operatorName = operator;
		isOperatorNameValid=true;
		  }else System.out.println("invalid Operator Name");
		  
		  if(amount!=0.0){
        rechargeAmount = amount;
		isRechargeAmountValid=true;
		  }
		  else  System.out.println("invalid Recharge amount");
		
		if(validity!=null){
        planValidity = validity;
		isPlanValidityValid=true;
		}
		else System.out.println("invalid Plan Validity ");
		
		if(payment!=null){
        paymentMode = payment;
		isPaymentModeValid=true;
		}
		else  System.out.println("invalid payment mode");
			
		if(txnId!=null){
        transactionId = txnId;
		isTransactionIDValid=true;
			}
			else System.out.println("invalid TransactionID");

        if(status!=false){
        isRechargeSuccessful = status;
		isRechargeSuccessfulValid=true;
		}
		else System.out.println("Recharge Failed");
		
		if(isCustomerNameValid&&isMobileNumberValid&&isOperatorNameValid&&isPaymentModeValid&&
		isPlanValidityValid&&isRechargeAmountValid&&isTransactionIDValid&&isRechargeSuccessfulValid){
			
		 isMobileRechargeDone = true;
		}

        return isMobileRechargeDone;
			}

    public static void fetchRechargeDetails() {

        System.out.println("Customer Name        : " + customerName);
        System.out.println("Mobile Number        : " + mobileNumber);
        System.out.println("Operator Name        : " + operatorName);
        System.out.println("Recharge Amount      : " + rechargeAmount);
        System.out.println("Plan Validity        : " + planValidity);
        System.out.println("Payment Mode         : " + paymentMode);
        System.out.println("Transaction ID       : " + transactionId);
        System.out.println("Recharge Successful  : " + isRechargeSuccessful);
        System.out.println("--------------------------------------------");
    }
	
}