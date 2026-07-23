class DispatchVehicle {

    public static void outOfDelivery() {

        System.out.println("Out Of Delivery Started");

        DeliveryAgent.reachDoorStep();

        System.out.println("Out Of Delivery Ended");
    }
}