class MaxAccountRunner {

    public static void main(String[] args) {

        boolean isMaxAccountCreated;

        isMaxAccountCreated = MaxAccount.createMaxAccount(
                "Sneha",
                "HL",
                "10/11/2005",
                12345567890L,
                "sneha@gmail.com",
                "sneha@123");

        System.out.println("Max Account Status : " + isMaxAccountCreated);

        if (isMaxAccountCreated) {
            MaxAccount.fetchMaxAccountDetails();
        } else {
            System.out.println("Max Account Creation Failed");
        }
    }
}