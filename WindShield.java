class WindShield {

    int id;
    String brand;
    String vehicle;
    String material;
    double price;
    String color;
    String size;
    String type;
    String model;
    boolean tinted;

    WindShield(int id, String brand, String vehicle, String material,
               double price, String color, String size,
               String type, String model, boolean tinted) {

        System.out.println("WindShield constructor invoked");

        this.id = id;
        this.brand = brand;
        this.vehicle = vehicle;
        this.material = material;
        this.price = price;
        this.color = color;
        this.size = size;
        this.type = type;
        this.model = model;
        this.tinted = tinted;
    }

    public void windShieldDetails() {

        System.out.println("WindShield Details Are:");
        System.out.println("The id is: " + id);
        System.out.println("The brand is: " + brand);
        System.out.println("The vehicle is: " + vehicle);
        System.out.println("The material is: " + material);
        System.out.println("The price is: " + price);
        System.out.println("The color is: " + color);
        System.out.println("The size is: " + size);
        System.out.println("The type is: " + type);
        System.out.println("The model is: " + model);
        System.out.println("Tinted: " + tinted);
        System.out.println("-------------------------");
    }
}