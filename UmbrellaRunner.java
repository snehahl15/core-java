class UmbrellaRunner {

    public static void main(String[] args) {

        Umbrella u1 = new Umbrella(
            1, "Puma", "Black", "Rain Umbrella",
            800, "Nylon", "Large", "Curved",
            "Plain", false
        );

        u1.umbrellaDetails();


        Umbrella u2 = new Umbrella(
            2, "Wildcraft", "Blue", "Travel Umbrella",
            1000, "Polyester", "Medium", "Straight",
            "Printed", true
        );

        u2.umbrellaDetails();


        Umbrella u3 = new Umbrella(
            3, "Johns", "Red", "Folding Umbrella",
            600, "Nylon", "Small", "Straight",
            "Plain", true
        );

        u3.umbrellaDetails();
    }
}