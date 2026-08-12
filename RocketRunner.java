class RocketRunner {

    public static void main(String[] args) {

        Rocket r1 = new Rocket(
            1, "PSLV", "India", "Satellite Launcher",
            44.4, 320000, "Solid Fuel",
            "ISRO", "Sriharikota", false
        );

        r1.rocketDetails();


        Rocket r2 = new Rocket(
            2, "Falcon 9", "USA", "Orbital Rocket",
            70, 549000, "Liquid Oxygen",
            "SpaceX", "Florida", true
        );

        r2.rocketDetails();


        Rocket r3 = new Rocket(
            3, "Ariane 5", "France", "Heavy Lift",
            53, 780000, "Liquid Hydrogen",
            "Arianespace", "French Guiana", false
        );

        r3.rocketDetails();
    }
}