class TyreRunner {

    public static void main(String[] args) {

        Tyre t1 = new Tyre(
            1, "MRF", "ZVTV", "Car",
            5000, "185/65 R15", "Rubber",
            "Radial", 5, true
        );

        t1.tyreDetails();


        Tyre t2 = new Tyre(
            2, "CEAT", "Milaze", "Car",
            4500, "175/65 R15", "Rubber",
            "Radial", 5, true
        );

        t2.tyreDetails();


        Tyre t3 = new Tyre(
            3, "Apollo", "Amazer", "Car",
            5500, "195/60 R16", "Rubber",
            "Radial", 6, true
        );

        t3.tyreDetails();
    }
}