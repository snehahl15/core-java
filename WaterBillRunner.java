class WaterBillRunner{
	public static void main (String[] args){
		WaterBill waterBill = new WaterBill();
		
		waterBill.id = "S-10";
		waterBill.subDevision ="S-414112";
		waterBill.rrNO ="S-41411";
		waterBill.rdgDate ="S-414112010";
		waterBill.dueDate ="01/01/2026";
		waterBill.presentRdg =3676000;
		waterBill.previousRdg =349400;
		waterBill.consumptionLiters =182000;
		waterBill.waterCharges =8416.00;
		waterBill.meterCharges =150.00;
		waterBill.sanitoryCharges =3682.00;
		waterBill.scForBorewell =200.00;
		waterBill.otherCharges =6149.00;
		waterBill.arrears =0.00;
		waterBill.interest =0.00;
		waterBill.totalAmount =18597.00;
		waterBill.advanceAmount =0.00;
		waterBill.netAmountDue =18597;
		
		
		String id=waterBill.id ;
	String subDevision = waterBill.subDevision;
	String rrNO=waterBill.rrNO;
	String rdgDate = waterBill.rdgDate;
	String dueDate = waterBill.dueDate;
	int presentRdg = waterBill.presentRdg ;
	int previousRdg = waterBill.previousRdg;
	int consumptionLiters = waterBill.consumptionLiters;
	double waterCharges = waterBill.waterCharges;
	double meterCharges = waterBill.meterCharges;
	double sanitoryCharges = waterBill.sanitoryCharges;
	double scForBorewell = waterBill.scForBorewell;
	double otherCharges = waterBill.otherCharges;
	double arrears = waterBill.arrears;
	double interest =waterBill.interest;
	double totalAmount =  waterBill.totalAmount;
	double advanceAmount= waterBill.advanceAmount;
	double netAmountDue= waterBill.advanceAmount;
	
	System.out.println("the water bill id:"+id);
	System.out.println("The Sub Devision:"+subDevision);
	System.out.println("The RR No:"+rrNO);
	System.out.println("The Rdg Date:"+rdgDate);
	System.out.println("The Due Date:"+dueDate);
	System.out.println("--------------------");
	System.out.println("The  Present Rdg:"+presentRdg);
	System.out.println("The previous Rdg:"+previousRdg);
	System.out.println("The Consumption Liters:"+consumptionLiters);
	System.out.println("--------------------");
	System.out.println("The Water Charges:"+waterCharges);
	System.out.println("The Meter Charges"+meterCharges);
	System.out.println("The Snitory Charges:"+sanitoryCharges);
	System.out.println("The S.C For  Borewell:"+scForBorewell);
 System.out.println("The Other charges:"+otherCharges);
	System.out.println("The arrears:"+arrears);
System.out.println("the interest"+interest);
System.out.println("the Totalamount:"+totalAmount);
System.out.println("--------------------");
System.out.println("The adance amount"+advanceAmount);
System.out.println("the net amount due"+netAmountDue)	;
	}





}