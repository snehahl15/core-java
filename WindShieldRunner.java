class WindShieldRunner {

    public static void main(String[] args) {

        WindShield w1 = new WindShield(
            1, "Saint-Gobain", "Car", "Laminated Glass",
            12000, "Clear", "Large", "Front",
            "Swift", false
        );

        w1.windShieldDetails();


        WindShield w2 = new WindShield(
            2, "AIS", "Car", "Laminated Glass",
            15000, "Green", "Large", "Front",
            "Honda City", true
        );

        w2.windShieldDetails();


        WindShield w3 = new WindShield(
            3, "Pilkington", "SUV", "Tempered Glass",
            18000, "Clear", "Extra Large", "Front",
            "Creta", false
        );

        w3.windShieldDetails();
    }
}