class XeroxRunner {

    public static void main(String[] args) {

        Xerox x1 = new Xerox(
            1, "Canon", "IR 2004N", "White",
            45000, "Laser", "A4", 20,
            "WiFi", true
        );

        x1.xeroxDetails();


        Xerox x2 = new Xerox(
            2, "HP", "LaserJet", "Black",
            35000, "Laser", "A4", 25,
            "USB", true
        );

        x2.xeroxDetails();


        Xerox x3 = new Xerox(
            3, "Epson", "WorkForce", "White",
            50000, "Inkjet", "A3", 30,
            "WiFi", true
        );

        x3.xeroxDetails();
    }
}