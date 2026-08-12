class SoftDrink {

    int id;
    String name;
    String brand;
    String flavor;
    double price;
    String size;
    String color;
    String container;
    String manufacturer;
    boolean carbonated;

    SoftDrink(int id, String name, String brand, String flavor,
              double price, String size, String color,
              String container, String manufacturer, boolean carbonated) {

        System.out.println("SoftDrink constructor invoked");

        this.id = id;
        this.name = name;
        this.brand = brand;
        this.flavor = flavor;
        this.price = price;
        this.size = size;
        this.color = color;
        this.container = container;
        this.manufacturer = manufacturer;
        this.carbonated = carbonated;
    }

    public void softDrinkDetails() {

        System.out.println("SoftDrink Details Are:");
        System.out.println("The id is: " + id);
        System.out.println("The name is: " + name);
        System.out.println("The brand is: " + brand);
        System.out.println("The flavor is: " + flavor);
        System.out.println("The price is: " + price);
        System.out.println("The size is: " + size);
        System.out.println("The color is: " + color);
        System.out.println("The container is: " + container);
        System.out.println("The manufacturer is: " + manufacturer);
        System.out.println("Carbonated: " + carbonated);
        System.out.println("-------------------------");
    }
}