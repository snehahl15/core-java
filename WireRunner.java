class WireRunner{
	public static void main (String[] args){
	//copy of the design
	Wire wire = new Wire();
	wire.wireBrand="Havells";
	wire.wirePrice=9876.00;
	          String brand = wire.wireBrand;
	           double havellsPrice = wire.wirePrice;
			   
			   
			   System.out.println("The Brand Of Wire is:"+brand);
			   
			   System.out.println("The Price Of The Havells is:"+havellsPrice);


    Wire wire1 = new Wire();
	wire1.wireBrand="Finolex";
	wire1.wirePrice=6785.00;
	     String  brand1 = wire1.wireBrand;
		 double finolexPrice=wire1.wirePrice;
		 
		 System.out.println("The Brand Of Wire Is:"+brand1);
		 System.out.println("The price Of The Finolex:"+finolexPrice);
	}

}