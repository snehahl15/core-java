class CarrierService {

    public static void pickUpPackage() {

        System.out.println("Pick Up Package Started");

        HubRouter.sortToZipCode();

        System.out.println("Pick Up Package Ended");
    }
}