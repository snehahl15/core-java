class Umbrella {

    int id;
    String brand;
    String color;
    String type;
    double price;
    String material;
    String size;
    String handleType;
    String pattern;
    boolean folding;

    Umbrella(int id, String brand, String color, String type,
             double price, String material, String size,
             String handleType, String pattern, boolean folding) {

        System.out.println("Umbrella constructor invoked");

        this.id = id;
        this.brand = brand;
        this.color = color;
        this.type = type;
        this.price = price;
        this.material = material;
        this.size = size;
        this.handleType = handleType;
        this.pattern = pattern;
        this.folding = folding;
    }

    public void umbrellaDetails() {

        System.out.println("Umbrella Details Are:");
        System.out.println("The id is: " + id);
        System.out.println("The brand is: " + brand);
        System.out.println("The color is: " + color);
        System.out.println("The type is: " + type);
        System.out.println("The price is: " + price);
        System.out.println("The material is: " + material);
        System.out.println("The size is: " + size);
        System.out.println("The handle type is: " + handleType);
        System.out.println("The pattern is: " + pattern);
        System.out.println("Folding: " + folding);
        System.out.println("-------------------------");
    }
}