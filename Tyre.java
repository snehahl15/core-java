class Tyre {

    int id;
    String brand;
    String model;
    String vehicleType;
    double price;
    String size;
    String material;
    String pattern;
    int warranty;
    boolean tubeless;

    Tyre(int id, String brand, String model, String vehicleType,
         double price, String size, String material,
         String pattern, int warranty, boolean tubeless) {

        System.out.println("Tyre constructor invoked");

        this.id = id;
        this.brand = brand;
        this.model = model;
        this.vehicleType = vehicleType;
        this.price = price;
        this.size = size;
        this.material = material;
        this.pattern = pattern;
        this.warranty = warranty;
        this.tubeless = tubeless;
    }

    public void tyreDetails() {

        System.out.println("Tyre Details Are:");
        System.out.println("The id is: " + id);
        System.out.println("The brand is: " + brand);
        System.out.println("The model is: " + model);
        System.out.println("The vehicle type is: " + vehicleType);
        System.out.println("The price is: " + price);
        System.out.println("The size is: " + size);
        System.out.println("The material is: " + material);
        System.out.println("The pattern is: " + pattern);
        System.out.println("The warranty is: " + warranty);
        System.out.println("Tubeless: " + tubeless);
        System.out.println("-------------------------");
    }
}