class ThinkPad {

    int id;
    String brand;
    String model;
    String processor;
    int ram;
    int storage;
    double price;
    String display;
    String operatingSystem;
    boolean touchscreen;

    ThinkPad(int id, String brand, String model, String processor,
             int ram, int storage, double price, String display,
             String operatingSystem, boolean touchscreen) {

        System.out.println("ThinkPad constructor invoked");

        this.id = id;
        this.brand = brand;
        this.model = model;
        this.processor = processor;
        this.ram = ram;
        this.storage = storage;
        this.price = price;
        this.display = display;
        this.operatingSystem = operatingSystem;
        this.touchscreen = touchscreen;
    }

    public void thinkPadDetails() {

        System.out.println("ThinkPad Details Are:");
        System.out.println("The id is: " + id);
        System.out.println("The brand is: " + brand);
        System.out.println("The model is: " + model);
        System.out.println("The processor is: " + processor);
        System.out.println("The RAM is: " + ram + " GB");
        System.out.println("The storage is: " + storage + " GB");
        System.out.println("The price is: " + price);
        System.out.println("The display is: " + display);
        System.out.println("The operating system is: " + operatingSystem);
        System.out.println("Touchscreen: " + touchscreen);
        System.out.println("-------------------------");
    }
}