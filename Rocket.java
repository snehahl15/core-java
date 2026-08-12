class Rocket {

    int id;
    String name;
    String country;
    String type;
    double height;
    double weight;
    String fuel;
    String manufacturer;
    String launchSite;
    boolean reusable;

    Rocket(int id, String name, String country, String type,
           double height, double weight, String fuel,
           String manufacturer, String launchSite, boolean reusable) {

        System.out.println("Rocket constructor invoked");

        this.id = id;
        this.name = name;
        this.country = country;
        this.type = type;
        this.height = height;
        this.weight = weight;
        this.fuel = fuel;
        this.manufacturer = manufacturer;
        this.launchSite = launchSite;
        this.reusable = reusable;
    }

    public void rocketDetails() {

        System.out.println("Rocket Details Are:");
        System.out.println("The id is: " + id);
        System.out.println("The name is: " + name);
        System.out.println("The country is: " + country);
        System.out.println("The type is: " + type);
        System.out.println("The height is: " + height);
        System.out.println("The weight is: " + weight);
        System.out.println("The fuel is: " + fuel);
        System.out.println("The manufacturer is: " + manufacturer);
        System.out.println("The launch site is: " + launchSite);
        System.out.println("Reusable: " + reusable);
        System.out.println("-------------------------");
    }
}