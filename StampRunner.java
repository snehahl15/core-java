class StampRunner {

    public static void main(String[] args) {

        Stamp s1 = new Stamp(
            1, "Approved Stamp", "Rubber", "Wood",
            "Round", 100, "Blue", "Medium",
            "Office", false
        );

        s1.stampDetails();


        Stamp s2 = new Stamp(
            2, "Paid Stamp", "Self Ink", "Plastic",
            "Square", 200, "Red", "Small",
            "Office", true
        );

        s2.stampDetails();


        Stamp s3 = new Stamp(
            3, "Date Stamp", "Rubber", "Wood",
            "Rectangle", 150, "Black", "Large",
            "School", false
        );

        s3.stampDetails();
    }
}