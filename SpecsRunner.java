class SpecsRunner {

    public static void main(String[] args) {

        Specs s1 = new Specs(
            1, "Ray-Ban", "Black", "Plastic",
            3000, "Blue Cut", "Round", "Medium",
            "Unisex", true
        );

        s1.specsDetails();


        Specs s2 = new Specs(
            2, "Lenskart", "Blue", "Metal",
            2000, "Anti Glare", "Square", "Large",
            "Men", true
        );

        s2.specsDetails();


        Specs s3 = new Specs(
            3, "Titan", "Brown", "Metal",
            4500, "UV Protection", "Oval", "Small",
            "Women", false
        );

        s3.specsDetails();
    }
}