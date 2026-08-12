class Specs {

    int id;
    String brand;
    String frameColor;
    String frameMaterial;
    double price;
    String lensType;
    String shape;
    String size;
    String gender;
    boolean powerLens;

    Specs(int id, String brand, String frameColor, String frameMaterial,
          double price, String lensType, String shape, String size,
          String gender, boolean powerLens) {

        System.out.println("Specs constructor invoked");

        this.id = id;
        this.brand = brand;
        this.frameColor = frameColor;
        this.frameMaterial = frameMaterial;
        this.price = price;
        this.lensType = lensType;
        this.shape = shape;
        this.size = size;
        this.gender = gender;
        this.powerLens = powerLens;
    }

    public void specsDetails() {

        System.out.println("Specs Details Are:");
        System.out.println("The id is: " + id);
        System.out.println("The brand is: " + brand);
        System.out.println("The frame color is: " + frameColor);
        System.out.println("The frame material is: " + frameMaterial);
        System.out.println("The price is: " + price);
        System.out.println("The lens type is: " + lensType);
        System.out.println("The shape is: " + shape);
        System.out.println("The size is: " + size);
        System.out.println("The gender is: " + gender);
        System.out.println("Power lens: " + powerLens);
        System.out.println("-------------------------");
    }
}