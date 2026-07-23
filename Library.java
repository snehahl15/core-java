class Library {

    static String studentName;
    static String bookTitle;
    static String authorName;
    static int bookId;
    static String issueDate;
    static String returnDate;
    static double fineAmount;
    static boolean isBookIssued;

    public static boolean issueBook(
            String sName,
            String bTitle,
            String aName,
            int bId,
            String iDate,
            String rDate,
            double fine,
            boolean issued) {

        boolean isBookIssueSuccessful = false;

        boolean isStudentNameValid = false;
        boolean isBookTitleValid = false;
        boolean isAuthorNameValid = false;
        boolean isBookIdValid = false;
        boolean isIssueDateValid = false;
        boolean isReturnDateValid = false;
        boolean isFineAmountValid = false;
        boolean isBookIssuedValid = false;

        if (sName != null) {
            studentName = sName;
            isStudentNameValid = true;
        } else {
            System.out.println("Invalid Student Name");
        }

        if (bTitle != null) {
            bookTitle = bTitle;
            isBookTitleValid = true;
        } else {
            System.out.println("Invalid Book Title");
        }

        if (aName != null) {
            authorName = aName;
            isAuthorNameValid = true;
        } else {
            System.out.println("Invalid Author Name");
        }

        if (bId != 0) {
            bookId = bId;
            isBookIdValid = true;
        } else {
            System.out.println("Invalid Book ID");
        }

        if (iDate != null) {
            issueDate = iDate;
            isIssueDateValid = true;
        } else {
            System.out.println("Invalid Issue Date");
        }

        if (rDate != null) {
            returnDate = rDate;
            isReturnDateValid = true;
        } else {
            System.out.println("Invalid Return Date");
        }

        if (fine != 0.0) {
            fineAmount = fine;
            isFineAmountValid = true;
        } else {
            System.out.println("Invalid Fine Amount");
        }

        if (issued != false) {
            isBookIssued = issued;
            isBookIssuedValid = true;
        } else {
            System.out.println("Book Issue Failed");
        }

        if (isStudentNameValid &&
            isBookTitleValid &&
            isAuthorNameValid &&
            isBookIdValid &&
            isIssueDateValid &&
            isReturnDateValid &&
            isFineAmountValid &&
            isBookIssuedValid) {

            isBookIssueSuccessful = true;
            System.out.println("Book Issued Successfully");
        }

        return isBookIssueSuccessful;
    }

    public static void fetchBookDetails() {

        System.out.println("Student Name : " + studentName);
        System.out.println("Book Title   : " + bookTitle);
        System.out.println("Author Name  : " + authorName);
        System.out.println("Book ID      : " + bookId);
        System.out.println("Issue Date   : " + issueDate);
        System.out.println("Return Date  : " + returnDate);
        System.out.println("Fine Amount  : " + fineAmount);
        System.out.println("Book Issued  : " + isBookIssued);
        System.out.println("--------------------------------------");
    }
}