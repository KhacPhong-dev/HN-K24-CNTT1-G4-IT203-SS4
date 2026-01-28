import java.util.Scanner;
public class BTTH {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập mã sách (LIB-xxxx-S): ");
        String bookId = sc.nextLine();
        if (!isValidBookId(bookId)) {
            System.out.println(" Mã sách không hợp lệ!");
            return;
        }

        System.out.print("Nhập mã ISBN: ");
        String isbn = sc.nextLine();
        if (!isValidISBN(isbn)) {
            System.out.println(" ISBN không hợp lệ!");
            return;
        }

        System.out.print("Nhập năm xuất bản: ");
        String yearStr = sc.nextLine();
        if (!isValidYear(yearStr)) {
            System.out.println(" Năm xuất bản không hợp lệ!");
            return;
        }
        int year = Integer.parseInt(yearStr);

        System.out.print("Nhập tên sách: ");
        String rawTitle = sc.nextLine();

        System.out.print("Nhập tên tác giả: ");
        String rawAuthor = sc.nextLine();

        String title = formatText(rawTitle);
        String author = formatText(rawAuthor);

        String label = buildFullInfo(bookId, title, author, year);

        System.out.println("\n----- KẾT QUẢ BIÊN MỤC -----");
        System.out.println("Mã sách chuẩn: " + bookId);
        System.out.println("Mã ISBN-10: " + isbn);
        System.out.println("Tên sách: " + title);
        System.out.println("Tác giả: " + author);
        System.out.println("Năm XB: " + year);
        System.out.printf("Trích dẫn: " + label);
        System.out.println("\n----------------------------");
        sc.close();
    }
    static boolean isValidBookId(String bookId) {
        return bookId.matches("^LIB-\\d{4}-S$");
    }

    static boolean isValidISBN(String isbn) {
        return isbn.matches("^\\d{10}$");
    }

    static boolean isValidYear(String yearStr) {
        if (!yearStr.matches("^\\d{4}$")) {
            return false;
        }
        int year = Integer.parseInt(yearStr);
        return year <= 2026;
    }

    static String formatText(String input) {
        String[] words = input.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String word : words) {
            if (word.length() > 0) {
                String formattedWord =
                        word.substring(0, 1).toUpperCase() +
                                word.substring(1).toLowerCase();
                result.append(formattedWord).append(" ");
            }
        }
        return result.toString().trim();
    }

    static String buildFullInfo(String bookId, String title, String author, int year) {
        StringBuilder sb = new StringBuilder();
        sb.append(bookId).append(" - ").append(title).append(" - ").append(author).append(" (").append(year).append(")");
        return sb.toString();
    }
}
