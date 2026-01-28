import java.util.Scanner;
public class Ex_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập tên sách: ");
        String rawTitle = sc.nextLine();

        System.out.print("Nhập tên tác giả: ");
        String rawAuthor = sc.nextLine();

        String title = formatTitle(rawTitle);
        String author = formatAuthor(rawAuthor);

        String result = String.format("[%s] - Tác giả: %s", title, author);
        System.out.println(result);
        sc.close();
    }
    static String formatTitle(String rawTitle) {
        String trimmed = rawTitle.trim().replaceAll("\\s+", " ");
        return trimmed.toUpperCase();
    }
    static String formatAuthor(String rawAuthor) {
        String trimmed = rawAuthor.trim().replaceAll("\\s+", " ");
        String[] words = trimmed.split(" ");
        StringBuilder formatted = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                formatted.append(Character.toUpperCase(word.charAt(0)));
                if (word.length() > 1) {
                    formatted.append(word.substring(1).toLowerCase());
                }
                formatted.append(" ");
            }
        }
        return formatted.toString().trim();
    }
}
