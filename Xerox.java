class Xerox {

    int id;
    String brand;
    String model;
    String color;
    double price;
    String type;
    String paperSize;
    int speed;
    String connectivity;
    boolean scanner;

    Xerox(int id, String brand, String model, String color,
          double price, String type, String paperSize,
          int speed, String connectivity, boolean scanner) {

        System.out.println("Xerox constructor invoked");

        this.id = id;
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.price = price;
        this.type = type;
        this.paperSize = paperSize;
        this.speed = speed;
        this.connectivity = connectivity;
        this.scanner = scanner;
    }

    public void xeroxDetails() {

        System.out.println("Xerox Details Are:");
        System.out.println("The id is: " + id);
        System.out.println("The brand is: " + brand);
        System.out.println("The model is: " + model);
        System.out.println("The color is: " + color);
        System.out.println("The price is: " + price);
        System.out.println("The type is: " + type);
        System.out.println("The paper size is: " + paperSize);
        System.out.println("The speed is: " + speed);
        System.out.println("The connectivity is: " + connectivity);
        System.out.println("Scanner available: " + scanner);
        System.out.println("-------------------------");
    }
}