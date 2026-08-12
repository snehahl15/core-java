class Stamp {

    int id;
    String name;
    String type;
    String material;
    String shape;
    double price;
    String color;
    String size;
    String usage;
    boolean selfInking;

    Stamp(int id, String name, String type, String material,
          String shape, double price, String color, String size,
          String usage, boolean selfInking) {

        System.out.println("Stamp constructor invoked");

        this.id = id;
        this.name = name;
        this.type = type;
        this.material = material;
        this.shape = shape;
        this.price = price;
        this.color = color;
        this.size = size;
        this.usage = usage;
        this.selfInking = selfInking;
    }

    public void stampDetails() {

        System.out.println("Stamp Details Are:");
        System.out.println("The id is: " + id);
        System.out.println("The name is: " + name);
        System.out.println("The type is: " + type);
        System.out.println("The material is: " + material);
        System.out.println("The shape is: " + shape);
        System.out.println("The price is: " + price);
        System.out.println("The color is: " + color);
        System.out.println("The size is: " + size);
        System.out.println("The usage is: " + usage);
        System.out.println("Self inking: " + selfInking);
        System.out.println("-------------------------");
    }
}