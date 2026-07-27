class KarnatakaRunner {

    public static void main(String[] args) {

        String cityName = "Tumakuru";

        String[] pinCodes = Karnataka.getPinCodesByCity(cityName);

        System.out.println("The PIN codes are:");

        if(pinCodes != null){
            for(String pinCode : pinCodes){
                System.out.println(pinCode);
            }
        }
    }
}