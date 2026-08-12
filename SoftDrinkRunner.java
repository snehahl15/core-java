class SoftDrinkRunner {

    public static void main(String[] args) {

        SoftDrink s1 = new SoftDrink(
            1, "Coca Cola", "Coca Cola", "Cola",
            40, "500ml", "Black", "Bottle",
            "Coca Cola India", true
        );

        s1.softDrinkDetails();


        SoftDrink s2 = new SoftDrink(
            2, "Sprite", "Coca Cola", "Lemon",
            40, "500ml", "Clear", "Bottle",
            "Coca Cola India", true
        );

        s2.softDrinkDetails();


        SoftDrink s3 = new SoftDrink(
            3, "Fanta", "Coca Cola", "Orange",
            40, "500ml", "Orange", "Bottle",
            "Coca Cola India", true
        );

        s3.softDrinkDetails();
    }
}