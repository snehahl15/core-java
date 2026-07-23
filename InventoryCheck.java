class InventoryCheck {

    public static void validate() {

        System.out.println("Validate Started");

        Warehouse.fetchFromAisle();

        System.out.println("Validate Ended");
    }
}