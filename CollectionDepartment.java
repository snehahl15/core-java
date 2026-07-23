class CollectionDepartment {

    public static void collect(String nationName,
                               String stateName,
                               String districtName,
                               double taxAmount) {

        RevenueDepartment.revenue(nationName,
                                  stateName,
                                  districtName,
                                  taxAmount);

    }

}