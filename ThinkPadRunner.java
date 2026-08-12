class ThinkPadRunner {

    public static void main(String[] args) {

        ThinkPad t1 = new ThinkPad(
            1, "Lenovo", "ThinkPad E14", "Intel i5",
            16, 512, 65000, "14 inch",
            "Windows 11", false
        );

        t1.thinkPadDetails();


        ThinkPad t2 = new ThinkPad(
            2, "Lenovo", "ThinkPad E16", "Intel i7",
            16, 1024, 85000, "16 inch",
            "Windows 11", false
        );

        t2.thinkPadDetails();


        ThinkPad t3 = new ThinkPad(
            3, "Lenovo", "ThinkPad X1", "Intel i5",
            8, 512, 90000, "14 inch",
            "Windows 11", true
        );

        t3.thinkPadDetails();
    }
}