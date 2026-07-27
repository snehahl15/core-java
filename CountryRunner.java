class CountryRunner {

    public static void main(String[] args) {
          String country="libya";
        String[] states = Country.getStates(country);
		System.out.println("the States are:");
        
            for (  String state : states) {
                System.out.println(state);
            }
       
	}
}	
        